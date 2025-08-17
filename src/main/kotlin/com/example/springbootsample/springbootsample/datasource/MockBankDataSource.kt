package com.example.springbootsample.springbootsample.model

class MockBankDataSource : BankDataSource {

    private val bankList = listOf<Bank>()

    override fun retriveBanks(): Collection<Bank> = bankList

}