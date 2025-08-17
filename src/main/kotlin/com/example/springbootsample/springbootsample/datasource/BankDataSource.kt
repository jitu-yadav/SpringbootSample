package com.example.springbootsample.springbootsample.model

interface BankDataSource {

    fun retriveBanks() : Collection<Bank>
}