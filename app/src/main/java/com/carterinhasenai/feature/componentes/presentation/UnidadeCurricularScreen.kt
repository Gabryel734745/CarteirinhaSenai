package com.carterinhasenai.feature.componentes.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.carterinhasenai.core.theme.SenaiColors
import com.carterinhasenai.feature.componentes.domain.UnidadeCurricular
import com.carterinhasenai.feature.componentes.domain.dataSource

/**
 * Lista de unidades curriculares (componentes curriculares) do aluno.
 */
@Composable
fun UnidadeCurricularContent(
    modifier: Modifier = Modifier,
    unidadesCurriculares: List<UnidadeCurricular>
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SenaiColors.Black)
            .padding(top = 16.dp, start = 16.dp, end = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(unidadesCurriculares) { unidadeCurricular ->
            UnidadeCurricularCard(
                unidadeCurricular = unidadeCurricular
            )
        }
    }
}

/**
 * Tela de Componentes Curriculares — busca os dados e exibe a lista.
 */
@Composable
fun UnidadeCurricularScreen() {
    val unidadesCurriculares = dataSource()
    UnidadeCurricularContent(
        unidadesCurriculares = unidadesCurriculares
    )
}
