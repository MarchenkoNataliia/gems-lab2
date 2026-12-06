<div align="center">

# Алмазний фонд

**Лабораторна робота 2 · XML, XSD, SAX / DOM / StAX, XSL**

*Java-застосунок, що читає колекцію дорогоцінних і напівдорогоцінних каменів з XML трьома різними парсерами, перевіряє її за XSD, сортує та перетворює через XSL.*

</div>

---

##  Можливості

| | Що робить |
|---|---|
|  **XSD-схема** | прості та комплексні типи, переліки, граничні значення, обов'язковий атрибут `id` типу `ID` |
|  **Три парсери** | **SAX**, **DOM** та **StAX** з єдиним інтерфейсом і спільним кодом |
|  **Сортування** | `Comparator`'и: за вагою, назвою (український алфавіт), походженням, прозорістю |
|  **Валідація** | перевірка XML за XSD ще до розбору |
|  **XSL-перетворення** | поділ списку на підсписки за коштовністю (`Precious` / `SemiPrecious`) |
|  **Логування** | `java.util.logging`: консоль + файл `logs/app.log`, усе в UTF-8 |
|  **Unit-тести** | JUnit 5: парсери, компаратори, валідатор, XSL |

##  Модель даних

Камінь (`Gem`) має такі характеристики:

| Поле | Опис |
|---|---|
| `id` | унікальний ідентифікатор (атрибут, тип `xs:ID`, формат `g1`, `g2`, …) |
| `Name` | назва каменю |
| `Preciousness` | `дорогоцінний` або `напівдорогоцінний` |
| `Origin` | місце видобутку |
| `VisualParameters` | колір, прозорість (0–100 %), кількість граней (4–15) |
| `Value` | вага в каратах (> 0) |

##  Структура проєкту

```
gems-lab2/
├── data/
│   ├── gems.xml                 # вхідні дані (8 каменів)
│   ├── gems.xsd                 # XSD-схема
│   └── gems.xsl                 # XSL-перетворення
├── src/main/java/ua/lab/gems/
│   ├── Main.java                # точка входу
│   ├── GemComparators.java      # компаратори
│   ├── XmlValidator.java        # валідація за XSD
│   ├── XslTransformer.java      # XSL-перетворення
│   ├── model/                   # Gem, VisualParameters, Preciousness
│   ├── parser/                  # SAX, DOM, StAX + GemBuilder
│   └── util/                    # AppLogger, XmlTags
├── src/test/java/ua/lab/gems/   # unit-тести
└── pom.xml
```

##  Як це працює

```
 gems.xml ──► XmlValidator (gems.xsd) ──► SAX / DOM / StAX ──► List<Gem> ──► Comparator
     │
     └──────────► XslTransformer (gems.xsl) ──► output/gems_grouped.xml
```

### Приклад XML

```xml
<Gem id="g2">
    <Name>Рубін</Name>
    <Preciousness>дорогоцінний</Preciousness>
    <Origin>М'янма</Origin>
    <VisualParameters>
        <Color>червоний</Color>
        <Transparency>80</Transparency>
        <Faces>10</Faces>
    </VisualParameters>
    <Value>3.10</Value>
</Gem>
```

### XSL: до і після

**До** — плоский список:

```xml
<Gems>
    <Gem id="g1">…дорогоцінний…</Gem>
    <Gem id="g5">…напівдорогоцінний…</Gem>
    <Gem id="g2">…дорогоцінний…</Gem>
    …
</Gems>
```

**Після** — підсписки за коштовністю:

```xml
<Gems>
    <Precious>
        <Gem id="g1">…</Gem>
        <Gem id="g2">…</Gem>
    </Precious>
    <SemiPrecious>
        <Gem id="g5">…</Gem>
        <Gem id="g6">…</Gem>
    </SemiPrecious>
</Gems>
```

### Приклад виводу

```
=== SaxGemParser — за вагою (зростання) ===
g3  Смарагд   | дорогоцінний      | Колумбія   | зелений    прозорість  70%, граней  8 |  1.80 кар.
g1  Діамант   | дорогоцінний      | ПАР        | безбарвний прозорість  95%, граней 12 |  2.50 кар.
g2  Рубін     | дорогоцінний      | М'янма     | червоний   прозорість  80%, граней 10 |  3.10 кар.
…
```

##  Валідація

Схема відхиляє некоректні дані, наприклад:

- прозорість поза діапазоном 0–100;
- кількість граней менше 4 або більше 15;
- невідоме значення `Preciousness` чи `Color`;
- дубльований або відсутній `id`.

##  Архітектурні рішення

- **Без дублювання коду:** `AbstractGemParser` (відкриття файлу, логування, обробка помилок), `GemBuilder` (перетворення тексту на типи), `XmlTags` (константи тегів).
- **UTF-8 скрізь:** файли читаються як байти, а не через `FileReader`; консоль і лог-файл пишуться в UTF-8.
- **Безпечний розбір XML:** увімкнено `FEATURE_SECURE_PROCESSING`, у StAX вимкнено DTD та зовнішні сутності.

##  Тести

| Клас | Що перевіряє |
|---|---|
| `GemParsersTest` | усі три парсери дають однаковий результат, обробка помилок |
| `GemBuilderTest` | побудова `Gem` з полів, помилкові значення |
| `GemComparatorsTest` | коректність сортувань, український алфавіт |
| `XmlValidatorTest` | валідний і невалідні XML |
| `XslTransformerTest` | групування та збереження кирилиці |
| `PreciousnessTest` | перетворення тексту на enum |

##  Технології

Java 17 · Maven · JAXP (SAX, DOM, StAX, XSLT, XML Schema) · JUnit 5 · `java.util.logging`

---

<div align="center">

Лабораторна робота 2 · ООП · 3 курс

</div>
