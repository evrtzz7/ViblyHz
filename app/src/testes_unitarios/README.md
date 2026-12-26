# Testes de unidade (`testes_unitarios`)

Testes de lógica que rodam no computador (JVM), **sem aparelho**. Valem para todos os flavors.

Cobrem sincronização, recomendação, parsers e extração de vídeo. Servem para pegar erro quando você muda uma lógica existente.

- Rodar (flavor github): `./gradlew :app:testGithubDebugUnitTest`
- Rodar (flavor foss): `./gradlew :app:testFossDebugUnitTest`
- Pasta configurada no `app/build.gradle.kts` (bloco `sourceSets`).
- O CI do projeto **não** roda estes testes.
