# Java_Intern

# Task -Stock Trading Platform

A Java-based stock trading simulation platform.

## Features

- View market data
- Buy stocks
- Sell stocks
- Manage portfolio
- Track profit/loss
- View transaction history
- Save portfolio data

                    ┌─────────────┐
                    │    Main     │
                    └──────┬──────┘
                           │
                           ↓
                 ┌──────────────────┐
                 │ TradingService   │
                 └───────┬──────────┘
                         │
              ┌──────────┴──────────┐
              ↓                     ↓
        ┌───────────┐          ┌───────────┐
        │   Market  │          │    User   │
        └─────┬─────┘          └─────┬─────┘
              │                      │
              ↓                      ↓
           Stocks               Portfolio
                                     │
                                     ↓
                               Transactions