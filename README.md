# Física & Química

Aplicativo Android nativo em Kotlin e layouts XML, pronto para abrir como projeto no Android Studio.

## Abrir e executar

1. Abra esta pasta no Android Studio.
2. Aguarde a sincronização do Gradle e instale o Android SDK 35 caso seja solicitado.
3. Execute a configuração `app` em um emulador ou dispositivo com Android 6.0 (API 23) ou superior.

O projeto não usa imagens remotas nem dependências de bibliotecas externas. `SplashActivity` é a tela inicial e abre o menu após dois segundos.

## Exercícios

O menu oferece velocidade, força, energia cinética, conversões Fahrenheit/Celsius, volume do paralelepípedo, equação de Torricelli e diluição. Na diluição, informe três valores e deixe vazio aquele que deseja calcular. Torricelli exibe `v²` e, quando há solução real, as raízes `±v`.

## Estrutura

- `app/src/main/java/com/example/appfisicaquimica/`: activities e cálculo/validação compartilhados.
- `app/src/main/res/layout/`: layouts XML do splash, menu e exercícios.
- `app/src/main/res/drawable/ic_science.xml`: ícone vetorial local.
- `app/src/main/AndroidManifest.xml`: registro de activities e launcher.

## Documentação e capturas

- [Documentação completa em PDF](docs/DOCUMENTACAO_EXERCICIOS.pdf): inclui os XMLs e códigos Kotlin, exemplos executados e evidências do aplicativo no celular.
- [Versão HTML da documentação](docs/DOCUMENTACAO_EXERCICIOS.html): documento editável, com as capturas incorporadas.
- `docs/screenshots/`: capturas reais da splash, menu e resultados dos oito exercícios.
