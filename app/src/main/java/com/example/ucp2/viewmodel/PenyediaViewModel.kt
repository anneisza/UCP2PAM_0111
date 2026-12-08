package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ucp2.AplikasiTernakKU
import androidx.lifecycle.createSavedStateHandle

fun CreationExtras.aplikasiTernakKU(): AplikasiTernakKU =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiTernakKU

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { LoginViewModel(aplikasiTernakKU().container.repositoryAuth) }
        initializer { RegisterViewModel(aplikasiTernakKU().container.repositoryAuth) }
        initializer {
            val c = aplikasiTernakKU().container
            HomeViewModel(c.repositoryDataHewan, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiTernakKU().container
            EntryViewModel(c.repositoryDataHewan, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiTernakKU().container
            DetailViewModel(this.createSavedStateHandle(), c.repositoryDataHewan, c.repositoryAuth)
        }
        initializer {
            val c = aplikasiTernakKU().container
            EditViewModel(this.createSavedStateHandle(), c.repositoryDataHewan, c.repositoryAuth)
        }
    }
}