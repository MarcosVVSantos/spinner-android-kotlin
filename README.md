# Spinner Android Kotlin

Aplicativo Android nativo em Kotlin com tema escuro, demonstrando o uso de **Spinner (dropdown)** para seleção de produtos com exibição dinâmica de imagem e cálculo de preço.

## Telas

| Tela | Descrição |
|------|-----------|
| **Splash** | Tela inicial com delay de 2 segundos |
| **Menu** | 4 opções de exercícios |
| **Produtos** | Seleção de tênis Nike com cálculo de total |
| **Lanchonete** | Pedidos com desconto de 5% para 3+ itens |
| **Papelaria** | Produtos com taxa de 10% |
| **Combustível** | Cálculo por litros (entrada decimal) |

## Tecnologias

- **Linguagem:** Kotlin
- **UI:** XML Layouts (sem Jetpack Compose)
- **Tema:** Material3 Dark — `Theme.Material3.Dark.NoActionBar`
- **Views:** `Spinner`, `ImageView`, `EditText`, `TextView`, `Button`
- **Navegação:** `startActivity` + `finish()`
- **SDK:** Min 24 / Target 34

## Configurações do projeto

```
Package:     com.example.spinner
MinSDK:      24
TargetSDK:   34
AGP:         8.2.0
Kotlin:      1.9.22
Gradle:      8.6
```

## Paleta de cores

| Nome | Hex |
|------|-----|
| `background` | `#1E1E2E` |
| `card` | `#2A2A40` |
| `button` | `#4F46E5` |
| `white` | `#FFFFFF` |

## Lógica de cálculo

**Produtos** — preço simples:
```
total = preço × quantidade
```

**Lanchonete** — desconto progressivo:
```
subtotal = preço × quantidade
desconto = subtotal × 5%  (se quantidade ≥ 3)
total    = subtotal − desconto
```

**Papelaria** — taxa de serviço:
```
subtotal = preço × quantidade
taxa     = subtotal × 10%
total    = subtotal + taxa
```

**Combustível** — entrada decimal:
```
total = litros × preço por litro
```

## Como executar

1. Clone o repositório
2. Abra no **Android Studio** via `File → Open`
3. Aguarde a sincronização do Gradle
4. Execute em emulador ou dispositivo físico (API 24+)

> **Imagens:** os drawables são placeholders coloridos. Substitua os arquivos em `res/drawable/` por imagens reais (`.jpg` / `.png`) mantendo os mesmos nomes: `produto1`, `produto2`, `produto3`, `hamburguer`, `pizza`, `salada`, `caderno`, `caneta`, `marcador`, `gasolina`, `etanol`, `diesel`.