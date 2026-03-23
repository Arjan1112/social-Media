package com.example.socialmedia.domain.model

data class `User.kt`(
    val id: Int,
    val username: String,
    val fullName: String,
    val avatarUrl: String,
    val bio: String,
    val followersCount: Int,
    val followingCount: Int
)
```

---

## File 3 — Missing packages you need to create now

I can see you're missing these — scroll up in your left panel and check. **Right-click `com.example.socialmedia` → New → Package** for each:
```
com.example.socialmedia.data.local
com.example.socialmedia.data.local.entity
com.example.socialmedia.data.remote
com.example.socialmedia.data.remote.dto