# FREDETENDO CLOUD

Protótipo Android em Java de um catálogo de serviços de cloud gaming.

## O que este projeto faz
- Exibe uma lista inicial de jogos e serviços.
- Abre os sites oficiais dos serviços escolhidos.
- Compila um APK de demonstração pelo GitHub Actions.

## O que ainda não faz
Este app não fornece servidores, não transmite jogos e não desbloqueia jogos pagos. Para streaming real, é necessário integrar um provedor de cloud gaming ou hospedar máquinas de jogos, o que envolve custos, licenças e capacidade de rede. Filas e limites são controlados pelo provedor.

## Gerar APK pelo GitHub no celular
1. Entre em github.com e crie uma conta ou entre na sua.
2. Toque em **New repository**. Nome: `FREDETENDO-CLOUD`. Deixe **Public** ou **Private** e crie.
3. Baixe este ZIP e extraia no celular.
4. No repositório, use **Add file > Upload files**. Envie os arquivos e pastas que estão dentro da pasta `FREDETENDO_CLOUD` (não envie a pasta externa como um único arquivo ZIP).
5. Toque em **Commit changes**.
6. Abra a aba **Actions**. Se aparecer uma tela pedindo autorização para workflows, autorize.
7. Abra **Build Android APK** e aguarde ficar verde.
8. Abra a execução concluída, desça até **Artifacts** e baixe `FREDETENDO-CLOUD-APK`.
9. Extraia o ZIP do Artifact. Dentro estará `app-debug.apk`.

## Requisitos
- Android Studio/Gradle para compilar localmente, ou GitHub Actions para compilar na nuvem.
- O workflow usa Java 17 e Android Gradle Plugin 8.7.3.
