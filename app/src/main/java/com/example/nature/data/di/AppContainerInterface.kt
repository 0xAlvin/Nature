package com.example.nature.data.di

import com.example.nature.data.local.AmphibianDao
import com.example.nature.data.repo.AmphibianRepository

interface AppContainerInterface{
    val amphibiansRepository : AmphibianRepository
    val amphibianDao: AmphibianDao
}