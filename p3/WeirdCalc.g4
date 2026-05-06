// GRAMMAR
grammar WeirdCalc;

// PARSER
program
    @init {WeirdCalc.env = new java.util.HashMap<>();}: 
    program line
    | ; // empty 

line:
    assignment SEMI
    | print SEMI;

assignment:
    IDENTIFIER EQUALS exp { WeirdCalc.env.put($IDENTIFIER.text, $exp.value); };

print:
    PRINT LPAREN exp RPAREN { System.out.println($exp.value); }
    | PRINT LPAREN RPAREN     { System.out.println(); };

exp returns [int value]:
    exp HASH item {
        if ($exp.value % $item.value == 0) {
            $value = 0;
        }
        else {
            $value = 1;
        }
    }
    | item { $value = $item.value; };

item returns [int value]:
    operand AT item { $value = Math.abs($operand.value + $item.value); }
    | operand TILDE item { $value = $operand.value * $operand.value + $item.value * $item.value; }
    | operand { $value = $operand.value; };

operand returns [int value]:
    DOLLAR operand {
        if ($operand.value < 0) {
            $value = -1;
        }
        else if ($operand.value > 0) {
            $value = 1;
        }
        else {
            $value = 0;
        }
      }
    | data {$value = $data.value;};

data returns [int value]:
    number {$value = $number.value;}
    | IDENTIFIER { // checks whether IDENTIFIER is a key in the dictionary
        if (WeirdCalc.env.containsKey($IDENTIFIER.text)) {
             $value = WeirdCalc.env.get($IDENTIFIER.text);
        }
        else {
            System.err.println($IDENTIFIER.text + " has not yet been initialized!");
            $value = 0;
        }
      };

number returns [int value]:
    MINUS DIGITS { $value = -1 * Integer.parseInt($DIGITS.text); }
    | DIGITS { $value =  Integer.parseInt($DIGITS.text); };

// LEXER
PRINT: 'print';
SEMI: ';';
EQUALS: '=';
LPAREN: '(';
RPAREN: ')';
HASH: '#';
AT: '@';
TILDE: '~';
DOLLAR: '$';
MINUS: '-';
// DIGITS must have at least one of [0-9]
DIGITS: DIGIT+;
fragment DIGIT: [0-9];
 // IDENTIFIER must at least start with [a-zA-Z]
IDENTIFIER: [a-zA-Z] IDENTIFIER_REST;
fragment IDENTIFIER_REST:
    [a-zA-Z0-9] IDENTIFIER_REST
    | ; // empty 
WHITE_SPACE: [ \t\n\r\f]+ -> skip;
LINE_COMMENT: '//' ~('\r'|'\n')* -> skip;
