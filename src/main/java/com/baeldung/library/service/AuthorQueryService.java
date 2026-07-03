package com.baeldung.library.service;

import java.text.MessageFormat;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import com.baeldung.library.dto.author.AuthorQueryRequest;
import com.baeldung.library.dto.author.AuthorQueryResponse;
import com.baeldung.library.exception.BadRequestException;
import com.baeldung.library.exception.enums.FaultType;
import com.baeldung.library.mapper.AuthorMapper;
import com.baeldung.library.repository.AuthorQueryRepository;
import com.baeldung.library.repository.projection.AuthorBookQueryResult;
import com.baeldung.library.repository.projection.AuthorQueryResult;

/**
 * Business operations for querying authors
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Service
public class AuthorQueryService {

    private final AuthorQueryRepository authorQueryRepository;
    private final AuthorMapper authorMapper;

    public AuthorQueryService(AuthorQueryRepository authorQueryRepository, AuthorMapper authorMapper) {
        this.authorQueryRepository = authorQueryRepository;
        this.authorMapper = authorMapper;
    }

    /**
     * Queries authors by filters
     *
     * @param authorQueryRequest
     *            author query request
     * @return paged author query response data
     */
    @Transactional(readOnly = true)
    public Page<AuthorQueryResponse> queryAuthors(AuthorQueryRequest authorQueryRequest) {
        Assert.notNull(authorQueryRequest, "authorQueryRequest cannot be null");
        validateBookCountFilters(authorQueryRequest);

        Page<AuthorQueryResult> authorQueryResults = authorQueryRepository.queryAuthor(authorQueryRequest);
        Map<UUID, List<AuthorBookQueryResult>> booksByAuthorId = getBooksByAuthorId(authorQueryResults.getContent());

        return authorQueryResults.map(result -> toQueryResponse(result, booksByAuthorId));
    }

    private void validateBookCountFilters(AuthorQueryRequest authorQueryRequest) {
        Integer minBookCount = authorQueryRequest.getMinBookCount();
        Integer maxBookCount = authorQueryRequest.getMaxBookCount();

        if (minBookCount != null && maxBookCount != null && minBookCount > maxBookCount) {
            throw new BadRequestException(
                    FaultType.BAD_REQUEST,
                    MessageFormat.format("Min book count [{0}] cannot be greater than max book count [{1}]", minBookCount, maxBookCount));
        }
    }

    private Map<UUID, List<AuthorBookQueryResult>> getBooksByAuthorId(List<AuthorQueryResult> authorQueryResults) {
        List<UUID> authorIds = authorQueryResults.stream()
                .map(AuthorQueryResult::authorId)
                .toList();

        List<AuthorBookQueryResult> authorBookQueryResultList = authorQueryRepository.queryAuthorBookResultByAuthorIdList(authorIds);

        return authorBookQueryResultList
                .stream()
                .collect(Collectors.groupingBy(AuthorBookQueryResult::authorId));
    }

    private AuthorQueryResponse toQueryResponse(AuthorQueryResult result, Map<UUID, List<AuthorBookQueryResult>> booksByAuthorId) {
        return authorMapper.toQueryResponse(result, booksByAuthorId.getOrDefault(result.authorId(), List.of()));
    }
}
