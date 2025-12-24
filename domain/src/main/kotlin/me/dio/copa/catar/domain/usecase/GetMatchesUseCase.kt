package com.seu.pacote.domain.usecase

import com.seu.pacote.domain.model.Match
import com.seu.pacote.domain.repository.MatchRepository

class GetMatchesUseCase(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<Match> {
        return repository.getMatches()
    }
}
