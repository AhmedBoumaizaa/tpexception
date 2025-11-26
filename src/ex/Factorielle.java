package ex;

class Factorielle
{ public static void main (String[] args)
{
    int i, nbEntiers=0, factorielle=1;
    int ancien;
    try{
        nbEntiers= Integer.parseInt(args[0]);
        if (nbEntiers < 0){
            throw new NegativeValueException("Negative value !");
        }
        else if(nbEntiers >= 20){
            throw new SuperieurAVeintException("Valeur superieur 20 !");
        }
        else{
            for (i=2;i<= nbEntiers;i++)
            {
                ancien=factorielle;
                factorielle *= i;
            }
            System.out.println(" Voila la factorielle des "+ nbEntiers +
                    " premiers entiers : "+ factorielle );
        }
        
    }
    catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("Aucun argument fourni !");
    }
    catch (NumberFormatException e)
    {
        System.out.println("n'ont numéric");
    }
    catch(NegativeValueException | SuperieurAVeintException n){
        System.out.print(n.getMessage());
    }
}}
