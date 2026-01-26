class Solution13 {
    public int romanToInt(String s) {
        int valorNumerico = 0;

        for (int i = 0; i < s.length(); i++) {
            char letraAtual = Character.toUpperCase(s.charAt(i));
            char letraAnterior = i == 0 ? ' ' : Character.toUpperCase(s.charAt(i - 1));

            switch (letraAtual) {
                case 'I' -> valorNumerico++;

                case 'V' -> {
                    if (letraAnterior == 'I')
                        valorNumerico -= 2;

                    valorNumerico += 5;
                }

                case 'X' -> {
                    if (letraAnterior == 'I')
                        valorNumerico -= 2;

                    valorNumerico += 10;
                }

                case 'L' -> {
                    if (letraAnterior == 'X')
                        valorNumerico -= 20;

                    valorNumerico += 50;
                }

                case 'C' -> {
                    if (letraAnterior == 'X')
                        valorNumerico -= 20;

                    valorNumerico += 100;
                }

                case 'D' -> {
                    if (letraAnterior == 'C')
                        valorNumerico -= 200;

                    valorNumerico += 500;
                }

                case 'M' -> {
                    if (letraAnterior == 'C')
                        valorNumerico -= 200;

                    valorNumerico += 1000;
                }
            }
        }

        return valorNumerico;
    }
}
