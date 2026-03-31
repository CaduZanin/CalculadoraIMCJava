void main(){

    String nome = IO.readln("Digite seu nome: ");
    char genero = IO.readln("Digite seu Gênero: ").charAt(0);
    double altura = Double.parseDouble(IO.readln("Digite sua Altura em metros: "));
    double peso = Double.parseDouble(IO.readln("Digite seu peso em quilos: "));

    double imc = (peso / (altura * altura));

    String classificacao = "";

    switch (genero) {
        case 'M', 'm':
            if  (imc >= 40)
                classificacao = "Obesidade Morbida";
            else if (imc >= 30)
                classificacao = "Obesidade Moderada";
            else if (imc >= 25)
                classificacao = "Obesidade Leve";
            else if (imc >= 20)
                classificacao = "Normal";
            else if (imc < 20)
                classificacao = "Abaixo do Normal";
            break;
        case 'F', 'f', 'N', 'n':
            if  (imc >= 39)
                classificacao = "Obesidade Morbida";
            else if (imc >= 29)
                classificacao = "Obesidade Moderada";
            else if (imc >= 24)
                classificacao = "Obesidade Leve";
            else if (imc >= 19)
                classificacao = "Normal";
            else if (imc < 19)
                classificacao = "Abaixo do Normal";
            break;
        default:
            IO.println("Você digitou um gênero inválido, por favor digite M para masculino ou F para feminino, prefiro não informar N");
            break;
    }
    IO.println("Seu nome é: " + nome);
    IO.println("Seu gênero é: " + genero);
    IO.println(String.format("Seu IMC é: %.2f",  imc));
    IO.println("Sua classificação é "+ classificacao);


}
