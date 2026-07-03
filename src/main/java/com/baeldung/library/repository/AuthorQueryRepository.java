package com.baeldung.library.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Selection;
import jakarta.persistence.criteria.Subquery;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.baeldung.library.domain.Author;
import com.baeldung.library.domain.AuthorBook;
import com.baeldung.library.domain.AuthorBook_;
import com.baeldung.library.domain.Author_;
import com.baeldung.library.domain.Book;
import com.baeldung.library.domain.Book_;
import com.baeldung.library.domain.base.AbstractIdentifiedEntity_;
import com.baeldung.library.dto.author.AuthorQueryRequest;
import com.baeldung.library.dto.common.PagingType;
import com.baeldung.library.repository.projection.AuthorBookQueryResult;
import com.baeldung.library.repository.projection.AuthorQueryResult;

/**
 * Criteria API for author queries
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Repository
public class AuthorQueryRepository {

    private final EntityManager entityManager;

    public AuthorQueryRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Queries authors by filters
     *
     * @param authorQueryRequest
     *            author query filters
     * @return paged author query result
     */
    public Page<AuthorQueryResult> queryAuthor(AuthorQueryRequest authorQueryRequest) {
        Long count = getQueryCount(authorQueryRequest).getSingleResult();

        PagingType pagingType = authorQueryRequest.getPagingType();
        Pageable pageable = PageRequest.of(
                pagingType.getPageNumber(),
                pagingType.getPageSize());

        TypedQuery<AuthorQueryResult> typedQuery = getQuery(authorQueryRequest);
        typedQuery.setFirstResult((int) pageable.getOffset());
        typedQuery.setMaxResults(pageable.getPageSize());

        return new PageImpl<>(typedQuery.getResultList(), pageable, count);
    }

    /**
     * Queries books for authors
     *
     * @param authorIdList
     *            author identifiers
     * @return author book query results
     */
    public List<AuthorBookQueryResult> queryAuthorBookResultByAuthorIdList(List<UUID> authorIdList) {
        if (CollectionUtils.isEmpty(authorIdList)) {
            return List.of();
        }

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<AuthorBookQueryResult> query = cb.createQuery(AuthorBookQueryResult.class);
        Root<AuthorBook> root = query.from(AuthorBook.class);
        Join<AuthorBook, Author> authorJoin = root.join(AuthorBook_.author);
        Join<AuthorBook, Book> bookJoin = root.join(AuthorBook_.book);

        query.select(
                cb.construct(
                        AuthorBookQueryResult.class,
                        authorJoin.get(AbstractIdentifiedEntity_.id),
                        bookJoin.get(AbstractIdentifiedEntity_.id),
                        bookJoin.get(Book_.isbn),
                        bookJoin.get(Book_.title)));
        query.where(authorJoin.get(AbstractIdentifiedEntity_.id).in(authorIdList));

        TypedQuery<AuthorBookQueryResult> typedQuery = entityManager.createQuery(query);
        return typedQuery.getResultList();
    }

    private TypedQuery<AuthorQueryResult> getQuery(AuthorQueryRequest request) {
        return buildQuery(request, false, AuthorQueryResult.class);
    }

    protected TypedQuery<Long> getQueryCount(AuthorQueryRequest request) {
        return buildQuery(request, true, Long.class);
    }

    @SuppressWarnings("unchecked")
    private <O> TypedQuery<O> buildQuery(AuthorQueryRequest request, boolean countQuery, Class<O> clazz) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<O> query = cb.createQuery(clazz);
        Root<Author> root = query.from(Author.class);

        if (countQuery) {
            query.select((Selection<? extends O>) cb.count(root.get(AbstractIdentifiedEntity_.id)));
        } else {
            Join<Author, AuthorBook> bookAuthorJoin = root.join(Author_.authorBooks, JoinType.LEFT);
            Expression<Long> bookCount = cb.count(bookAuthorJoin);

            query.select(
                    (Selection<? extends O>) cb.construct(
                            AuthorQueryResult.class,
                            root.get(AbstractIdentifiedEntity_.id),
                            root.get(Author_.name),
                            root.get(Author_.birthDate),
                            root.get(Author_.originCountry),
                            bookCount));
            query.groupBy(
                    root.get(AbstractIdentifiedEntity_.id),
                    root.get(Author_.name),
                    root.get(Author_.birthDate),
                    root.get(Author_.originCountry));
            List<Predicate> havingPredicates = getHavingPredicates(cb, bookCount, request);
            if (!havingPredicates.isEmpty()) {
                query.having(havingPredicates.toArray(Predicate[]::new));
            }
            query.orderBy(cb.asc(root.get(Author_.name)));
        }

        List<Predicate> predicates = getPredicates(cb, root, request);
        if (countQuery) {
            predicates.addAll(getBookCountPredicates(cb, query, root, request));
        }
        if (!predicates.isEmpty()) {
            query.where(cb.and(predicates.toArray(Predicate[]::new)));
        }

        return entityManager.createQuery(query);
    }

    private List<Predicate> getPredicates(CriteriaBuilder cb, Root<Author> root, AuthorQueryRequest request) {
        List<Predicate> predicates = new ArrayList<>();

        if (request.getName() != null && !request.getName().isBlank()) {
            predicates.add(
                    cb.like(
                            cb.lower(root.get(Author_.name)),
                            "%" + request.getName().toLowerCase() + "%"));
        }

        if (request.getBirthDate() != null) {
            predicates.add(cb.equal(root.get(Author_.birthDate), request.getBirthDate()));
        }

        if (request.getOriginCountry() != null) {
            predicates.add(cb.equal(root.get(Author_.originCountry), request.getOriginCountry()));
        }

        return predicates;
    }

    private List<Predicate> getHavingPredicates(CriteriaBuilder cb, Expression<Long> bookCount, AuthorQueryRequest request) {
        List<Predicate> predicates = new ArrayList<>();

        if (request.getMinBookCount() != null) {
            predicates.add(cb.ge(bookCount, request.getMinBookCount().longValue()));
        }
        if (request.getMaxBookCount() != null) {
            predicates.add(cb.le(bookCount, request.getMaxBookCount().longValue()));
        }

        return predicates;
    }

    private List<Predicate> getBookCountPredicates(CriteriaBuilder cb, CriteriaQuery<?> query, Root<Author> root, AuthorQueryRequest request) {
        List<Predicate> predicates = new ArrayList<>();

        if (request.getMinBookCount() != null) {
            predicates.add(cb.ge(createBookCountSubquery(cb, query, root), request.getMinBookCount().longValue()));
        }
        if (request.getMaxBookCount() != null) {
            predicates.add(cb.le(createBookCountSubquery(cb, query, root), request.getMaxBookCount().longValue()));
        }

        return predicates;
    }

    private Subquery<Long> createBookCountSubquery(CriteriaBuilder cb, CriteriaQuery<?> query, Root<Author> root) {
        Subquery<Long> subquery = query.subquery(Long.class);
        Root<AuthorBook> authorBook = subquery.from(AuthorBook.class);
        subquery.select(cb.count(authorBook));
        subquery.where(cb.equal(authorBook.get(AuthorBook_.author), root));
        return subquery;
    }

}
