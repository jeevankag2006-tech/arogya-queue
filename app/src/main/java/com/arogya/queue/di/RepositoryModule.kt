package com.arogya.queue.di

import com.arogya.queue.data.repository.*
import com.arogya.queue.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindQueueRepository(
        queueRepositoryImpl: QueueRepositoryImpl
    ): QueueRepository

    @Binds
    @Singleton
    abstract fun bindBedRepository(
        fakeBedRepository: FakeBedRepository
    ): BedRepository

    @Binds
    @Singleton
    abstract fun bindPharmacyRepository(
        fakePharmacyRepository: FakePharmacyRepository
    ): PharmacyRepository

    @Binds
    @Singleton
    abstract fun bindCityRepository(
        fakeCityRepository: FakeCityRepository
    ): CityRepository

    @Binds
    @Singleton
    abstract fun bindPatientRepository(
        patientRepositoryImpl: PatientRepositoryImpl
    ): PatientRepository
}
