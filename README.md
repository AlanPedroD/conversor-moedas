# Conversor de Moedas 💱

Um conversor de moedas em Java que utiliza a API ExchangeRate-API para obter cotações em tempo real, permitindo conversões precisas entre diferentes moedas da América Latina e o Dólar americano.

## 📋 Descrição

Este projeto foi desenvolvido em Java e oferece uma interface de linha de comando (CLI) intuitiva para converter valores monetários entre diferentes moedas. O programa consome a API ExchangeRate-API para garantir taxas de câmbio atualizadas e precisas.

## ✨ Funcionalidades

- ✅ Conversão em tempo real usando API externa
- ✅ Suporte para múltiplas moedas:
    - Dólar (USD) ⇔ Peso Argentino (ARS)
    - Dólar (USD) ⇔ Real Brasileiro (BRL)
    - Dólar (USD) ⇔ Peso Colombiano (COP)
- ✅ Formatação de números no padrão brasileiro
- ✅ Validação de entrada de dados
- ✅ Exibição da taxa de conversão atual
- ✅ Informação da última atualização das cotações
- ✅ Tratamento de erros robusto
- ✅ Interface de menu interativo

## 🚀 Tecnologias Utilizadas

- **Java 11+** (usa HttpClient moderno)
- **Gson** - biblioteca para parsing de JSON
- **ExchangeRate-API** - API de cotações de moedas em tempo real
- **IntelliJ IDEA** - IDE de desenvolvimento

## 📦 Pré-requisitos

Antes de executar o projeto, certifique-se de ter:

- [Java JDK 11 ou superior](https://www.oracle.com/java/technologies/downloads/)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/download/) (recomendado)
- Chave de API do [ExchangeRate-API](https://www.exchangerate-api.com/) (gratuita)
- Biblioteca Gson adicionada ao projeto

## 🔧 Configuração

### 1. Obter a chave da API

1. Acesse [ExchangeRate-API](https://www.exchangerate-api.com/)
2. Crie uma conta gratuita
3. Copie sua chave de API

### 2. Configurar a variável de ambiente

O projeto utiliza a variável de ambiente `EXCHANGE_API_KEY` para armazenar a chave da API de forma segura.

**No Windows (PowerShell):**

```powershell
$env:EXCHANGE_API_KEY="sua_chave_aqui"
```

**No Windows (Prompt de Comando):**

```cmd
set EXCHANGE_API_KEY=sua_chave_aqui
```

**No Linux/Mac:**

```bash
export EXCHANGE_API_KEY="sua_chave_aqui"
```

**Configurar permanentemente no IntelliJ:**

1. Vá em `Run` → `Edit Configurations`
2. Selecione sua configuração de execução
3. Em `Environment variables`, adicione: `EXCHANGE_API_KEY=sua_chave_aqui`

### 3. Adicionar a biblioteca Gson

**No IntelliJ IDEA:**

1. Vá em `File` → `Project Structure` → `Libraries`
2. Clique em `+` → `From Maven`
3. Digite: `com.google.code.gson:gson:2.10.1`
4. Clique em `OK`

## 🎯 Como Executar

### No IntelliJ IDEA

1. Abra o projeto no IntelliJ
2. Configure a variável de ambiente (veja seção acima)
3. Localize a classe `ConversorMoeda.java`
4. Clique com botão direito → `Run 'ConversorMoeda.main()'`

### Via linha de comando

```bash
# Compilar (certifique-se que gson.jar está no classpath)
javac -cp gson-2.10.1.jar ConversorMoeda.java

# Executar
java -cp .:gson-2.10.1.jar ConversorMoeda
```

## 💻 Como Usar

Ao executar o programa, você verá o seguinte menu:

```
Seja bem vindo(a) ao conversor de moeda (API):
Escolha uma opção:
1) Dólar ⇒ Peso argentino (USD → ARS)
2) Peso argentino ⇒ Dólar (ARS → USD)
3) Dólar ⇒ Real brasileiro (USD → BRL)
4) Real brasileiro ⇒ Dólar (BRL → USD)
5) Dólar ⇒ Peso colombiano (USD → COP)
6) Peso colombiano ⇒ Dólar (COP → USD)
7) Sair

Opção:
```

### Exemplo de conversão

```
Opção: 3
Digite o valor em USD que deseja converter para BRL: 100

------------------------------
Dólar ⇒ Real brasileiro (USD → BRL)
Taxa (USD → BRL): 4,95
Valor inserido: 100 USD
Resultado: 495,00 BRL
Última atualização: Wed, 10 Dec 2025 00:00:01 +0000
------------------------------
```

## 🏗️ Estrutura do Projeto

```
ConversorMoeda/
├── src/
│   └── ConversorMoeda.java    # Classe principal com toda a lógica
├── README.md                   # Este arquivo
└── ConversorMoeda.iml         # Arquivo de configuração do IntelliJ
```

## 🔍 Funcionalidades Técnicas

- **Consumo de API REST**: Utiliza `HttpClient` do Java 11+
- **Parsing JSON**: Usa biblioteca Gson para processar respostas da API
- **Formatação localizada**: Números formatados no padrão brasileiro (pt-BR)
- **Validação robusta**: Tratamento de erros de entrada e de API
- **Segurança**: Chave da API armazenada em variável de ambiente
- **Encoding seguro**: URLs encodadas corretamente com UTF-8

## ⚠️ Tratamento de Erros

O programa trata diversos cenários de erro:

- ❌ Variável de ambiente não configurada
- ❌ Valores inválidos inseridos pelo usuário
- ❌ Erros de conexão com a API
- ❌ Respostas de erro da API
- ❌ Problemas de parsing JSON

## 📚 API Utilizada

**ExchangeRate-API v6**

- Endpoint: `https://v6.exchangerate-api.com/v6/{API_KEY}/pair/{base}/{target}/{amount}`
- Plano gratuito: 1.500 requisições/mês
- Documentação: https://www.exchangerate-api.com/docs

## 🎓 Aprendizados do Projeto

Este projeto demonstra:

- Consumo de APIs REST em Java
- Uso de bibliotecas externas (Gson)
- Tratamento de exceções
- Boas práticas de segurança (variáveis de ambiente)
- Formatação e internacionalização
- Validação de entrada do usuário

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para:

1. Fazer um fork do projeto
2. Criar uma branch (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abrir um Pull Request

### Sugestões de melhorias

- Adicionar mais pares de moedas
- Criar interface gráfica (GUI)
- Implementar histórico de conversões
- Adicionar suporte a conversões personalizadas
- Cache de taxas para reduzir chamadas à API

## 📝 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

## 👤 Autor

**Seu Nome**

- GitHub: [@seu-usuario](https://github.com/seu-usuario)
- LinkedIn: [Seu Perfil](https://linkedin.com/in/seu-perfil)

## 📌 Status do Projeto

✅ **Concluído e Funcional**

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!

## 🐛 Problemas Conhecidos

Se encontrar o erro "EXCHANGE_API_KEY não definida", certifique-se de ter configurado a variável de ambiente corretamente antes de executar o programa.