# TP10 - Application Android avec Retrofit

<div align="center">

![Android](https://img.shields.io/badge/Android-Kotlin%2FJava-green?logo=android)
![Retrofit](https://img.shields.io/badge/Retrofit-2.x-orange)
![Spring Boot](https://img.shields.io/badge/Backend-Spring%20Boot-brightgreen)

**Application mobile Android native connectée à une API REST Spring Boot**

</div>

---

## 🎯 Fonctionnalités

| Feature | Description |
|---------|-------------|
| 📋 Liste | Affichage des comptes en RecyclerView |
| ➕ Ajout | Création de nouveaux comptes |
| ✏️ Modification | Édition des comptes existants |
| 🗑️ Suppression | Suppression avec confirmation |
| 🔄 JSON/XML | Switch entre formats de données |

## 🏗️ Architecture

```
app/src/main/java/ma/projet/
├── MainActivity.java              # Activité principale (UI + logique)
└── restclient/
    ├── adapter/
    │   └── CompteAdapter.java     # RecyclerView Adapter
    ├── api/
    │   └── CompteService.java     # Interface Retrofit
    ├── config/
    │   └── RetrofitClient.java    # Configuration HTTP
    ├── entities/
    │   ├── Compte.java            # Modèle de données
    │   └── CompteList.java        # Wrapper XML
    └── repository/
        └── CompteRepository.java  # Couche d'accès données
```

## 📱 Configuration Réseau

### Émulateur Android Standard
```java
BASE_URL = "http://10.0.2.2:8082/"
```

### LDPlayer / Appareil Physique
```java
BASE_URL = "http://192.168.1.xxx:8082/"  // IP de votre PC
```

### Via ADB Reverse
```bash
adb reverse tcp:8082 tcp:8082
BASE_URL = "http://127.0.0.1:8082/"
```

## 🚀 Lancement

1. **Démarrer le backend Spring Boot** (port 8082)
2. **Ouvrir le projet dans Android Studio**
3. **Configurer l'IP** dans `RetrofitClient.java`
4. **Run** sur émulateur ou appareil

## 📸 Démonstration

https://github.com/user-attachments/assets/2d2fb646-e47f-4806-9af7-4303f66107d0

## ⚠️ Permissions AndroidManifest.xml

```xml
<uses-permission android:name="android.permission.INTERNET" />
<application android:usesCleartextTraffic="true">
```

---
*TP10 - Développement Mobile Android*
