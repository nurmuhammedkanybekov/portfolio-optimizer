import sqlite3
import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
import os

db_path = os.path.join(os.path.dirname(__file__), '../database/portfolio.db')
conn = sqlite3.connect(db_path)

print("Python: Connected to database.")

query = "SELECT * FROM assets"
df = pd.read_sql(query, conn)
conn.close()

print(f"Python: Loaded {len(df)} assets.")
print(df)

num_portfolios = 5000
all_weights = np.zeros((num_portfolios, len(df)))
ret_arr = np.zeros(num_portfolios)
vol_arr = np.zeros(num_portfolios)
sharpe_arr = np.zeros(num_portfolios)

# Extract expected returns and volatility (risk) from our data
expected_returns = df['expected_return'].values
volatility = df['risk'].values

for ind in range(num_portfolios):
    # Create random weights (percentages) for each stock
    weights = np.array(np.random.random(len(df)))
    weights = weights / np.sum(weights)  # Make sure they add up to 100%
    
    all_weights[ind, :] = weights
    
    # Calculate Portfolio Return
    # (Weight * Return)
    ret_arr[ind] = np.sum((expected_returns * weights))
    
    # Calculate Portfolio Risk (Simplified for this demo)
    # In real life, we would use a Covariance Matrix here.
    # Here we take a weighted average of risk for demonstration.
    vol_arr[ind] = np.sum((volatility * weights))
    
    # Sharpe Ratio = Return / Risk
    sharpe_arr[ind] = ret_arr[ind] / vol_arr[ind]

# 4. Find the Best Portfolio
max_sharpe_idx = sharpe_arr.argmax()
max_sharpe_return = ret_arr[max_sharpe_idx]
max_sharpe_vol = vol_arr[max_sharpe_idx]
best_weights = all_weights[max_sharpe_idx, :]

print("-" * 30)
print(f"Best Portfolio Found!")
print(f"Return: {max_sharpe_return*100:.2f}%")
print(f"Risk: {max_sharpe_vol*100:.2f}%")
print(f"Sharpe Ratio: {sharpe_arr[max_sharpe_idx]:.2f}")
print("-" * 30)
print("Asset Allocation:")
for i, ticker in enumerate(df['ticker']):
    print(f"{ticker}: {best_weights[i]*100:.2f}%")

# 5. Plot the Efficient Frontier
plt.figure(figsize=(10, 6))
plt.scatter(vol_arr, ret_arr, c=sharpe_arr, cmap='viridis')
plt.colorbar(label='Sharpe Ratio')
plt.xlabel('Volatility (Risk)')
plt.ylabel('Return')
plt.scatter(max_sharpe_vol, max_sharpe_return, c='red', s=50, edgecolors='black', label='Max Sharpe Ratio')
plt.title('Portfolio Optimization (Efficient Frontier)')
plt.legend()
plt.savefig(os.path.join(os.path.dirname(__file__), 'efficient_frontier.png'))
print("Chart saved as 'efficient_frontier.png'")