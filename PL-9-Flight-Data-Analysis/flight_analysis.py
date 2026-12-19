import pandas as pd
import numpy as np
import matplotlib.pyplot as plt

# Load data
df = pd.read_csv('airlines_flights_data.csv')

# Pastikan numerik
df['days_left'] = pd.to_numeric(df['days_left'], errors='coerce')
df['duration'] = pd.to_numeric(df['duration'], errors='coerce')
df['price'] = pd.to_numeric(df['price'], errors='coerce')

# Hapus NaN
df = df.dropna(subset=['days_left', 'duration', 'price'])

plt.figure(figsize=(14, 5))

# =========================
# 1. Days Left vs Price
# =========================
x1 = df['days_left'].values
y = df['price'].values

m1, c1 = np.polyfit(x1, y, 1)
x1_line = np.array([x1.min(), x1.max()])
y1_line = m1 * x1_line + c1

plt.subplot(1, 2, 1)
plt.scatter(x1, y, color='gray', alpha=0.4, s=15)
plt.plot(x1_line, y1_line, color='red', linewidth=2)
plt.xlabel('Days Left')
plt.ylabel('Price')
plt.title('Days Left vs Price')

# =========================
# 2. Duration vs Price
# =========================
x2 = df['duration'].values

m2, c2 = np.polyfit(x2, y, 1)
x2_line = np.array([x2.min(), x2.max()])
y2_line = m2 * x2_line + c2

plt.subplot(1, 2, 2)
plt.scatter(x2, y, color='gray', alpha=0.4, s=15)
plt.plot(x2_line, y2_line, color='red', linewidth=2)
plt.xlabel('Duration')
plt.ylabel('Price')
plt.title('Duration vs Price')

plt.tight_layout()
plt.show()
