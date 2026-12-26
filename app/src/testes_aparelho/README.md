# Testes instrumentados (`testes_aparelho`)

Testes que rodam **no aparelho ou no emulador**. Valem para todos os flavors.

Incluem as migrações do banco Room (`AppDatabaseMigrationsTest`), que impedem perda de dados numa atualização. Não remova sem revisar.

- Rodar com aparelho conectado: `./gradlew :app:connectedGithubDebugAndroidTest`
- Pasta configurada no `app/build.gradle.kts` (bloco `sourceSets`).
- O CI do projeto **não** roda estes testes.
