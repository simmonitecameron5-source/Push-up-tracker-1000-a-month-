
.github/workflows/build-apk.yml
{
  "expo": {
    "name": "1000 Push-Ups",
    "slug": "pushup-1000-mobile",
    "version": "1.0.0",
    "orientation": "portrait",
    "userInterfaceStyle": "dark",
    "android": {
      "package": "com.pushup1000.mobile",
      "permissions": ["POST_NOTIFICATIONS"]
    },
    "plugins": [
      [
        "expo-notifications",
        {
          "color": "#22c55e"
        }
      ]
    ]
  }
}
