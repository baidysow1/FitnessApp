# FitnessApp

Aplicació Android feta amb Kotlin i Jetpack Compose per consultar i editar el perfil d'un usuari.

## Funcionalitats

- Veure les dades del perfil
- Editar les dades amb camps de text i menús desplegables
- Guardar o cancel·lar els canvis

Les dades només es guarden en memòria (sense Firebase).

## Estructura

| Fitxer | Funció |
|---|---|
| `MainActivity.kt` | Estat del perfil i navegació |
| `ProfileScreen.kt` | Consulta de les dades |
| `EditProfileScreen.kt` | Modificació de les dades |
| `ComponentsPerfil.kt` | Model `Perfil`, avatar, targetes i selector |

## Com executar-la

Obre el projecte amb Android Studio i prem **Run**.
