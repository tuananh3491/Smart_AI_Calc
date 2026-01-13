package com.example.smart_ui_calc.ui.features.basic_caculator


interface CalculatorButton{
    val label: String
    val colorType: ButtonType
}

enum class SimpleButton(override val label:String, override val colorType: ButtonType): CalculatorButton {
    AC("AC", ButtonType.Special1), PAREN("( )", ButtonType.Special2), PERCENT("%", ButtonType.Special2), DIVIDE("÷", ButtonType.Special2),
    SEVEN("7", ButtonType.Number), EIGHT("8", ButtonType.Number), NINE("9", ButtonType.Number), MULTIPLY("×", ButtonType.Special2),
    FOUR("4", ButtonType.Number), FIVE("5", ButtonType.Number), SIX("6", ButtonType.Number), MINUS("-", ButtonType.Special2),
    ONE("1", ButtonType.Number), TWO("2", ButtonType.Number), THREE("3", ButtonType.Number), PLUS("+", ButtonType.Special2),
    ZERO("0", ButtonType.Number), DOT(".", ButtonType.Number), DELETE("⌫", ButtonType.Number), EQUAL("=", ButtonType.Action)
}

enum class ScientificButton(override val label:String, override val colorType: ButtonType): CalculatorButton {
    phi("φ", ButtonType.Special2), e1("e", ButtonType.Special2), In("In", ButtonType.Special2), log("log", ButtonType.Special2),
    sin("sin", ButtonType.Special2), cos("cos", ButtonType.Special2), tan("tan", ButtonType.Special2), pi("π", ButtonType.Special2),
    e2("e", ButtonType.Special2), cb3("3√", ButtonType.Special2), cb2("√", ButtonType.Special2), caret("^", ButtonType.Special2),
    AC("AC", ButtonType.Special1), PAREN("( )", ButtonType.Special2), PERCENT("%", ButtonType.Special2), DIVIDE("÷", ButtonType.Special2),
    SEVEN("7", ButtonType.Number), EIGHT("8", ButtonType.Number), NINE("9", ButtonType.Number), MULTIPLY("×", ButtonType.Special2),
    FOUR("4", ButtonType.Number), FIVE("5", ButtonType.Number), SIX("6", ButtonType.Number), MINUS("-", ButtonType.Special2),
    ONE("1", ButtonType.Number), TWO("2", ButtonType.Number), THREE("3", ButtonType.Number), PLUS("+", ButtonType.Special2),
    ZERO("0", ButtonType.Number), DOT(".", ButtonType.Number), DELETE("⌫", ButtonType.Number), EQUAL("=", ButtonType.Action)
}

enum class ButtonType{ Number, Special1, Special2, Action}