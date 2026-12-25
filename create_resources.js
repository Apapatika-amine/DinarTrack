const fs = require('fs');

// Create directory structure
const dirs = [
    "C:/Users/AMINE/DinarTrack/app/src/main/res/values",
    "C:/Users/AMINE/DinarTrack/app/src/main/res/values-night", 
    "C:/Users/AMINE/DinarTrack/app/src/main/res/values-ar",
    "C:/Users/AMINE/DinarTrack/app/src/main/res/drawable",
    "C:/Users/AMINE/DinarTrack/app/src/main/res/xml"
];

for (const dir of dirs) {
    fs.mkdirSync(dir, { recursive: true });
}

// English strings.xml
fs.writeFileSync("C:/Users/AMINE/DinarTrack/app/src/main/res/values/strings.xml", 
`<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">Dinar Track</string>
    <string name="nav_home">Home</string>
    <string name="nav_transactions">Transactions</string>
    <string name="nav_statistics">Statistics</string>
    <string name="nav_budgets">Budgets</string>
    <string name="nav_settings">Settings</string>
    <string name="settings_theme">Theme</string>
    <string name="settings_language">Language</string>
    <string name="settings_backup">Backup</string>
    <string name="settings_restore">Restore</string>
    <string name="home_balance">Balance: %s DZD</string>
    <string name="income_total">Total Income</string>
    <string name="expense_total">Total Expenses</string>
    <string name="transactions_empty">No transactions yet</string>
    <string name="add_transaction">Add Transaction</string>
    <string name="budgets_empty">No budgets set up</string>
    <string name="backup_title">Backup Data</string>
    <string name="restore_title">Restore Data</string>
    <string name="restore_success">Data restored successfully!</string>
    <string name="backup_success">Backup saved successfully!</string>
    <string name="error_invalid_file">Invalid backup file format</string>
    <string name="theme_light">Light</string>
    <string name="theme_dark">Dark</string>
    <string name="theme_system">System Default</string>
    <string name="lang_arabic">Arabic</string>
    <string name="lang_english">English</string>
    <string name="lang_french">French</string>
</resources>`);

// Night colors.xml
fs.writeFileSync("C:/Users/AMINE/DinarTrack/app/src/main/res/values-night/colors.xml",
`<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="primary">#4CAF50</color>
    <color name="on_primary">#FFFFFF</color>
    <color name="secondary">#FFC107</color>
    <color name="on_secondary">#000000</color>
    <color name="background">#121212</color>
    <color name="surface">#1E1E1E</color>
    <color name="error">#CF6679</color>
    <color name="income_color">#81C784</color>
    <color name="expense_color">#E57373</color>
    <color name="neutral_1">#1E1E1E</color>
    <color name="neutral_2">#2D2D2D</color>
    <color name="neutral_3">#3D3D3D</color>
    <color name="text_primary">#FFFFFF</color>
    <color name="text_secondary">#B0B0B0</color>
    <color name="divider">#424242</color>
</resources>`);

// Default colors.xml for light theme
fs.writeFileSync("C:/Users/AMINE/DinarTrack/app/src/main/res/values/colors.xml",
`<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="primary">#2E7D32</color>
    <color name="on_primary">#FFFFFF</color>
    <color name="secondary">#FFC107</color>
    <color name="on_secondary">#000000</color>
    <color name="background">#F5F5F5</color>
    <color name="surface">#FFFFFF</color>
    <color name="error">#B00020</color>
    <color name="income_color">#4CAF50</color>
    <color name="expense_color">#F44336</color>
    <color name="neutral_1">#FAFAFA</color>
    <color name="neutral_2">#F5F5F5</color>
    <color name="neutral_3">#EEEEEE</color>
    <color name="text_primary">#212121</color>
    <color name="text_secondary">#757575</color>
    <color name="divider">#E0E0E0</color>
</resources>`);

console.log("Resource directories and strings created successfully");
