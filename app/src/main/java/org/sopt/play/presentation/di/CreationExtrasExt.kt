package org.sopt.play.presentation.di

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import org.sopt.play.PlaySoptApplication
import org.sopt.play.data.di.AppContainer

val CreationExtras.appContainer: AppContainer
    get() = (checkNotNull(this[APPLICATION_KEY]) as PlaySoptApplication).container
