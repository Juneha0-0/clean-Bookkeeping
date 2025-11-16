# 記帳本 - Android 記帳應用程式

一款簡約美觀的 Android 記帳應用程式，使用 Jetpack Compose 開發，支援本地資料儲存和雲端備份。

## 功能特色

### ✨ 核心功能
- **收支記錄**：快速記錄收入和支出
- **分類管理**：預設多種常用分類，支援自訂
- **統計報表**：按月份查看收支統計和分類分析
- **簡約 UI**：現代化的 Material Design 3 設計

### 💾 資料管理
- **本地儲存**：使用 JSON 格式儲存在本地，無需資料庫
- **資料匯出**：支援匯出為 JSON 檔案
- **資料匯入**：可從 JSON 檔案恢復資料
- **雲端備份**：支援 Google Drive 和 OneDrive（需配置）

### 🎨 設計特點
- Material Design 3 設計語言
- 支援淺色/深色主題
- 流暢的動畫效果
- 直覺的操作體驗

## 技術架構

### 開發技術
- **語言**：Kotlin
- **UI 框架**：Jetpack Compose
- **架構模式**：MVVM
- **導航**：Navigation Compose
- **狀態管理**：StateFlow

### 主要依賴
```gradle
// Jetpack Compose
implementation("androidx.compose.material3:material3")
implementation("androidx.navigation:navigation-compose:2.7.5")
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")

// JSON 序列化
implementation("com.google.code.gson:gson:2.10.1")

// 雲端服務
implementation("com.google.android.gms:play-services-auth:20.7.0")
implementation("com.google.apis:google-api-services-drive:v3-rev20231212-2.0.0")
implementation("com.microsoft.graph:microsoft-graph:5.80.0")
```

## 專案結構

```
app/src/main/java/com/example/myapplication/
├── data/
│   ├── model/              # 資料模型
│   │   ├── Transaction.kt
│   │   ├── Category.kt
│   │   ├── TransactionType.kt
│   │   └── AppData.kt
│   └── repository/         # 資料儲存
│       └── LocalDataRepository.kt
├── viewmodel/              # ViewModel
│   └── ExpenseViewModel.kt
├── ui/
│   ├── screens/            # 畫面
│   │   ├── HomeScreen.kt
│   │   ├── AddTransactionScreen.kt
│   │   ├── StatisticsScreen.kt
│   │   ├── CategoriesScreen.kt
│   │   └── SettingsScreen.kt
│   ├── components/         # UI 元件
│   │   ├── TransactionCard.kt
│   │   └── SummaryCard.kt
│   └── theme/              # 主題設定
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── navigation/             # 導航
│   └── Screen.kt
├── cloud/                  # 雲端服務
│   ├── GoogleDriveService.kt
│   └── OneDriveService.kt
└── MainActivity.kt
```

## 資料格式

應用程式使用 JSON 格式儲存資料在本地檔案 `expense_data.json`：

```json
{
  "transactions": [
    {
      "id": "uuid",
      "amount": 100.0,
      "category": {
        "id": "uuid",
        "name": "餐飲",
        "icon": "restaurant",
        "color": "#FF6B6B",
        "type": "EXPENSE"
      },
      "type": "EXPENSE",
      "note": "午餐",
      "date": 1234567890,
      "createdAt": 1234567890
    }
  ],
  "categories": [...],
  "lastModified": 1234567890
}
```

## 預設分類

### 支出分類
- 餐飲 🍽️
- 交通 🚗
- 購物 🛍️
- 娛樂 🎬
- 醫療 🏥
- 教育 📚
- 居家 🏠
- 其他 ⋯

### 收入分類
- 薪資 💰
- 獎金 🎁
- 投資 📈
- 其他收入 💵

## 使用說明

### 基本操作
1. **新增交易**：點擊右下角的 ➕ 按鈕
2. **選擇類型**：選擇「支出」或「收入」
3. **輸入金額**：輸入交易金額
4. **選擇分類**：從預設分類中選擇
5. **添加備註**：可選填備註資訊
6. **選擇日期**：預設為當前日期，可修改
7. **儲存**：點擊儲存按鈕完成

### 查看統計
- 點擊頂部的統計圖示查看月度報表
- 查看各分類的支出/收入佔比
- 查看總收入、總支出和餘額

### 資料備份
1. **本地匯出**：設定 → 匯出到本地 → 選擇儲存位置
2. **本地匯入**：設定 → 從本地匯入 → 選擇 JSON 檔案
3. **雲端備份**：設定 → 匯出到雲端 → 選擇服務（需配置）

## 雲端服務配置

### Google Drive
1. 前往 [Google Cloud Console](https://console.cloud.google.com/)
2. 建立新專案或選擇現有專案
3. 啟用 Google Drive API
4. 建立 OAuth 2.0 憑證
5. 下載 `google-services.json` 並放置在 `app/` 目錄

### OneDrive
1. 前往 [Azure Portal](https://portal.azure.com/)
2. 註冊新的應用程式
3. 配置重定向 URI
4. 建立 `res/raw/msal_config.json` 配置檔案
5. 填入 Client ID 和相關設定

## 系統需求

- **最低 SDK**：Android 8.0 (API 26)
- **目標 SDK**：Android 14 (API 36)
- **編譯 SDK**：Android 14 (API 36)

## 開發環境

- Android Studio Hedgehog | 2023.1.1 或更新版本
- Kotlin 1.9.0 或更新版本
- Gradle 8.0 或更新版本

## 建置專案

```bash
# Clone 專案
git clone <repository-url>

# 開啟 Android Studio
# File → Open → 選擇專案目錄

# 同步 Gradle
# 點擊 "Sync Project with Gradle Files"

# 執行應用程式
# 選擇裝置或模擬器，點擊 Run
```

## 授權

本專案僅供學習和個人使用。

## 參考

- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io/)
- [Google Drive API](https://developers.google.com/drive)
- [Microsoft Graph API](https://docs.microsoft.com/graph)

## 更新日誌

### v1.0.0 (2024)
- ✅ 基本收支記錄功能
- ✅ 分類管理
- ✅ 統計報表
- ✅ 本地 JSON 儲存
- ✅ 資料匯入/匯出
- ✅ Material Design 3 UI
- 🚧 Google Drive 整合（開發中）
- 🚧 OneDrive 整合（開發中）

## 聯絡方式

如有問題或建議，歡迎提出 Issue。
