package Inicio;

import logica.Categoria;
import logica.ClienteComun;
import logica.ClienteDeLaCasa;
import logica.ClienteFrecuente;
import logica.ClientePreferencial;
import logica.Fachada;
import logica.Ingrediente;
import logica.Insumo;
import logica.Item;
import logica.Menu;
import logica.UnidadProcesadora;

public class DatosPrueba {

    public static void cargar() {

        Fachada fachada = Fachada.getInstancia();
        Menu menu = Menu.getInstancia();

        //TipoClientes
        //Unidad procesadora
        UnidadProcesadora cocina = new UnidadProcesadora("Cocina");
        UnidadProcesadora bar = new UnidadProcesadora("Bar");

        ///////////////////////////////////////////////////////////////////////
        //Insumos
        Insumo carneEdicion = new Insumo("Carne edicion especial", 1, 2);
        Insumo panHamburguesa = new Insumo("Pan de hamburguesa", 1, 80);
        Insumo carneVacuna = new Insumo("Carne vacuna", 1, 95);
        Insumo carnePollo = new Insumo("Carne de pollo", 1, 88);
        Insumo carneVeggie = new Insumo("Hamburguesa veggie", 1, 60);
        Insumo carneMixta = new Insumo("Carne mixta", 1, 89);
        Insumo quesoCheddar = new Insumo("Queso cheddar", 1, 85);
        Insumo quesoMozzarella = new Insumo("Queso mozzarella", 1, 70);
        Insumo quesoCheescake = new Insumo("Queso Para el cheesecake", 1, 70);
        Insumo bacon = new Insumo("Bacon", 1, 76);
       
        Insumo huevo = new Insumo("Huevo", 1, 90);
        Insumo lechuga = new Insumo("Lechuga", 1, 68);
        Insumo tomate = new Insumo("Tomate", 1, 72);
        Insumo pepinillo = new Insumo("Pepinillo", 1, 58);
        Insumo ketchup = new Insumo("Ketchup", 1, 85);
        Insumo mayonesa = new Insumo("Mayonesa", 1, 79);        
        Insumo barbacoa = new Insumo("Salsa barbacoa", 1, 2);
        Insumo salsaPicante = new Insumo("Salsa picante", 1, 48);
        Insumo panSinGluten = new Insumo("Pan sin gluten", 1, 35);
        Insumo panBrioche = new Insumo("Pan brioche", 1, 59);
        Insumo panMolde = new Insumo("Pan de molde", 1, 33);
        Insumo panMini = new Insumo("Mini pan de hamburguesa", 1, 47);     
        Insumo guacamole = new Insumo("Guacamole", 1, 37);
        Insumo papasFritas = new Insumo("Papas fritas", 1, 97);
        Insumo salsaAlioli = new Insumo("Salsa alioli", 1, 70);    
        Insumo cocaCola = new Insumo("Coca-Cola", 1, 90);
        Insumo cocaColaZero = new Insumo("Coca-Cola Zero", 1, 85);
        Insumo fanta = new Insumo("Fanta", 1, 88);
        Insumo sprite = new Insumo("Sprite", 1, 80);
        Insumo aguaMineral = new Insumo("Agua mineral", 1, 95);
        Insumo cafeInsumo = new Insumo("Cafe", 1, 95);
        Insumo jugoNaranja = new Insumo("Jugo de naranja", 1, 70);
        Insumo limonada = new Insumo("Limonada casera", 1, 50);
        Insumo teHelado = new Insumo("Té helado", 1, 55);
        //cervezas
        Insumo cervezaRubia = new Insumo("Cerveza rubia", 1, 80);
        Insumo cervezaNegra = new Insumo("Cerveza negra", 1, 75);
        Insumo cervezaRoja = new Insumo("Cerveza roja", 1, 68);
        Insumo cervezaIpa = new Insumo("Cerveza IPA", 1, 70);
        Insumo cervezaApa = new Insumo("Cerveza APA", 1, 62);
        Insumo cervezaHoney = new Insumo("Cerveza Honey", 1, 77);
        Insumo cervezaSinAlcohol = new Insumo("Cerveza sin alcohol", 1, 2);
        //postres
        Insumo vainilla = new Insumo("Vainilla", 1, 40);
        Insumo azucar = new Insumo("Azucar", 1, 40);
        Insumo dulceDeLeche = new Insumo("Dulce de leche", 1, 40);
        Insumo cacao = new Insumo("Cacao", 1, 40);
        Insumo harina = new Insumo("Harina", 1, 40);
        Insumo leche = new Insumo("Leche", 1, 40);
        //Entradas        
        Insumo bastonesMozzarella = new Insumo("Bastones de mozzarella", 1, 35);

        //////////////////////////////////////////////////////////////
        //Categorias
        Categoria hamburguesas = new Categoria("Hamburguesas");
        Categoria entradas = new Categoria("Entradas");
        Categoria postres = new Categoria("Postres");
        Categoria bebidas = new Categoria("Bebidas");
        Categoria cervezas = new Categoria("Cervezas");

        /////////////////////////////ITEMS////////////////////////////////////////
      
        
        
        ////////////////////////////   Bebidas //////////////////////////////
        
        // coca - esta en menu 
        Ingrediente coacola = new Ingrediente(cocaCola, 1);
        Item cocacola = new Item("Coca cola", 150, bar, bebidas);
        cocacola.agregarIngredientes(coacola);

        // coca Zero - esta en menu
        Ingrediente coacolazero = new Ingrediente(cocaColaZero, 1);
        Item cocacolazero = new Item("Coca cola zero", 170, bar, bebidas);
        cocacolazero.agregarIngredientes(coacolazero);

        // fanta - esta en menu
        Ingrediente fanta1 = new Ingrediente(fanta, 1);
        Item Fanta = new Item("Fanta", 180, bar, bebidas);
        Fanta.agregarIngredientes(fanta1);

        // sprite - esta en menu
        Ingrediente sprite1 = new Ingrediente(sprite, 1);
        Item Sprite = new Item("Sprite", 180, bar, bebidas);
        Sprite.agregarIngredientes(sprite1);

        // agua sin gas - esta en menu
        Ingrediente aguaMineral1 = new Ingrediente(aguaMineral, 1);
        Item aguaMineralItem = new Item("Agua mineral", 180, bar, bebidas);
        aguaMineralItem.agregarIngredientes(aguaMineral1);

        // agua con gas - esta en menu
        Ingrediente cafeIngrediente = new Ingrediente(cafeInsumo, 1);
        Item cafe = new Item("Cafe", 180, bar, bebidas);
        cafe.agregarIngredientes(cafeIngrediente);

        //jugo de naranja - esta en menu
        Ingrediente jugo = new Ingrediente(jugoNaranja, 1);
        Item jugodenaranja = new Item("Jugo de naranja", 280, bar, bebidas);
        jugodenaranja.agregarIngredientes(jugo);

        // limonada - esta en menu
        Ingrediente liomonada1 = new Ingrediente(limonada, 1);
        Item limonadafresca = new Item("Limonada fresca", 180, bar, bebidas);
        limonadafresca.agregarIngredientes(liomonada1);

        // te frio - esta en menu
        Ingrediente tefrio1 = new Ingrediente(teHelado, 1);
        Item tefrio = new Item("Te frio de limon", 180, bar, bebidas);
        tefrio.agregarIngredientes(tefrio1);

        Ingrediente aguaDeCoco = new Ingrediente(new Insumo("Agua de coco", 1, 80), 1);
        Ingrediente jugoManzana = new Ingrediente(new Insumo("Jugo de manzana", 1, 60), 1);
        Ingrediente limonadaMenta = new Ingrediente(new Insumo("Limonada con menta", 1, 50), 1);
        Ingrediente smoothieFresa = new Ingrediente(new Insumo("Smoothie de fresa", 1, 70), 1);
        Ingrediente jugoPiña = new Ingrediente(new Insumo("Jugo de piña", 1, 65), 1);

        Item aguaDeCocoItem = new Item("Agua de coco", 150, bar, bebidas);
        aguaDeCocoItem.agregarIngredientes(aguaDeCoco);

        Item jugoManzanaItem = new Item("Jugo de manzana", 180, bar, bebidas);
        jugoManzanaItem.agregarIngredientes(jugoManzana);

        Item limonadaMentaItem = new Item("Limonada con menta", 200, bar, bebidas);
        limonadaMentaItem.agregarIngredientes(limonadaMenta);

        Item smoothieFresaItem = new Item("Smoothie de fresa", 250, bar, bebidas);
        smoothieFresaItem.agregarIngredientes(smoothieFresa);

        Item jugoPinyaItem = new Item("Jugo de piña", 220, bar, bebidas);
        jugoPinyaItem.agregarIngredientes(jugoPiña);

// Agregar al menú
        ///////////// Cervesas ////
        
        //cerveza rubia - esta en menu
        Ingrediente cervezarubia = new Ingrediente(cervezaRubia, 1);
        Item CervezaRubia = new Item("Cerveza rubia", 280, bar, cervezas);
        CervezaRubia.agregarIngredientes(cervezarubia);

        // cerveza negra - esta en menu
        Ingrediente cervezanegra = new Ingrediente(cervezaNegra, 1);
        Item Cervezanegra = new Item("Cerveza negra", 280, bar, cervezas);
        Cervezanegra.agregarIngredientes(cervezanegra);

        // cerveza roja - esta en menu
        Ingrediente cervezaroja = new Ingrediente(cervezaRoja, 1);
        Item Cervezaroja = new Item("Cerveza roja", 280, bar, cervezas);
        Cervezaroja.agregarIngredientes(cervezaroja);

        // cerveza ipa - esta en menu
        Ingrediente cervezaipa = new Ingrediente(cervezaIpa, 1);
        Item Cervezaipa = new Item("Cerveza ipa", 280, bar, cervezas);
        Cervezaipa.agregarIngredientes(cervezaipa);

        //cerveza apa - esta en menu
        Ingrediente cervezaapa = new Ingrediente(cervezaApa, 1);
        Item Cervezaapa = new Item("Cerveza apa", 280, bar, cervezas);
        Cervezaapa.agregarIngredientes(cervezaapa);

        //cerveza honey - esta en menu
        Ingrediente cervezahoney = new Ingrediente(cervezaHoney, 1);
        Item Cervezahoney = new Item("Cerveza honey", 280, bar, cervezas);
        Cervezahoney.agregarIngredientes(cervezahoney);

        //cerveza sin Alcohol - esta en menu
        Ingrediente cervezasinAlcohol1 = new Ingrediente(cervezaSinAlcohol, 1);
        Item cervezasinAlcohol = new Item("Cerveza sin alcohol", 280, bar, cervezas);
        cervezasinAlcohol.agregarIngredientes(cervezasinAlcohol1);

        ///////////////////////////Entradas////////////////////////////
        
        Ingrediente guacamoleExtra = new Ingrediente(guacamole, 3);
        Ingrediente panDeAjo = new Ingrediente(new Insumo("Pan de ajo", 1, 50), 1);
        Ingrediente salsaTzatziki = new Ingrediente(new Insumo("Salsa tzatziki", 1, 60), 1);
        Ingrediente cebollaRostizada = new Ingrediente(new Insumo("Cebolla rostizada", 1, 55), 1);
        Ingrediente jalapeno = new Ingrediente(new Insumo("Jalapeños", 1, 40), 2);

// Nuevos Items de Entradas
        Item guacamoleExtraItem = new Item("Guacamole extra", 250, cocina, entradas);
        guacamoleExtraItem.agregarIngredientes(guacamoleExtra);

        Item panDeAjoItem = new Item("Pan de ajo", 180, cocina, entradas);
        panDeAjoItem.agregarIngredientes(panDeAjo);

        Item salsaTzatzikiItem = new Item("Salsa tzatziki", 150, cocina, entradas);
        salsaTzatzikiItem.agregarIngredientes(salsaTzatziki);

        Item cebollaRostizadaItem = new Item("Cebolla rostizada", 220, cocina, entradas);
        cebollaRostizadaItem.agregarIngredientes(cebollaRostizada);

        Item jalapenoItem = new Item("Jalapeños", 200, cocina, entradas);
        jalapenoItem.agregarIngredientes(jalapeno);

        // Papas con guacamole - esta en menu
        Ingrediente entrada = new Ingrediente(guacamole, 2);
        Ingrediente entrada1 = new Ingrediente(papasFritas, 3);
        Item papasconguacamole = new Item("Papas con guacamole", 250, cocina, entradas);
        papasconguacamole.agregarIngredientes(entrada);
        papasconguacamole.agregarIngredientes(entrada1);

        // Papas con alioli - esta en menu
        Ingrediente entrada2 = new Ingrediente(salsaAlioli, 2);
        Ingrediente entrada3 = new Ingrediente(papasFritas, 3);
        Item papasconalioli = new Item("Papas con alioli", 200, cocina, entradas);
        papasconalioli.agregarIngredientes(entrada2);
        papasconalioli.agregarIngredientes(entrada3);

        // Papas con Salsa picante - esta en menu
        Ingrediente entrada4 = new Ingrediente(salsaPicante, 2);
        Ingrediente entrada5 = new Ingrediente(papasFritas, 3);
        Item papasconpicante = new Item("Papas con salsa picante", 220, cocina, entradas);
        papasconpicante.agregarIngredientes(entrada4);
        papasconpicante.agregarIngredientes(entrada5);

        // Bastones de mozzarella - esta en menu
        Ingrediente bastones = new Ingrediente(bastonesMozzarella, 5);
        Item bastonesdemozzarella = new Item("Bastones de mozzarella", 250, cocina, entradas);
        bastonesdemozzarella.agregarIngredientes(bastones);

        // papas cheddar - esta en menu
        Ingrediente entrada6 = new Ingrediente(papasFritas, 3);
        Ingrediente salsachedar = new Ingrediente(quesoCheddar, 2);
        Item papasconCheddar = new Item("Papas con cheddar", 250, cocina, entradas);
        papasconCheddar.agregarIngredientes(entrada6);
        papasconCheddar.agregarIngredientes(salsachedar);
        ///////////////////Postres////////////////////
        //Flan - esta en menu  
        Ingrediente egg1 = new Ingrediente(huevo, 6);
        Ingrediente vainilla1 = new Ingrediente(vainilla, 1);
        Ingrediente leche1 = new Ingrediente(leche, 4);
        Ingrediente azucar1 = new Ingrediente(azucar, 4);
        Ingrediente ddl = new Ingrediente(dulceDeLeche, 4);
        Item flan = new Item("Flan con dulce de leche", 259, cocina, postres);
        flan.agregarIngredientes(egg1);
        flan.agregarIngredientes(vainilla1);
        flan.agregarIngredientes(leche1);
        flan.agregarIngredientes(azucar1);
        flan.agregarIngredientes(ddl);

        //Brownie de chocolate - esta en menu
        Ingrediente egg2 = new Ingrediente(huevo, 6);
        Ingrediente cacao1 = new Ingrediente(cacao, 3);
        Ingrediente leche2 = new Ingrediente(leche, 4);
        Ingrediente azucar2 = new Ingrediente(azucar, 4);
        Ingrediente ddl1 = new Ingrediente(dulceDeLeche, 4);
        Ingrediente harina2 = new Ingrediente(harina, 4);
        Item brownie = new Item("Brownie de chocolate con dulce de leche", 339, cocina, postres);
        brownie.agregarIngredientes(egg2);
        brownie.agregarIngredientes(cacao1);
        brownie.agregarIngredientes(leche2);
        brownie.agregarIngredientes(azucar2);
        brownie.agregarIngredientes(ddl1);
        brownie.agregarIngredientes(harina2);

        //Helado de vainilla con dulce de leche - esta en menu
        Ingrediente egg3 = new Ingrediente(huevo, 6);
        Ingrediente vainilla2 = new Ingrediente(vainilla, 1);
        Ingrediente leche3 = new Ingrediente(leche, 4);
        Ingrediente azucar3 = new Ingrediente(azucar, 4);
        Ingrediente ddl2 = new Ingrediente(dulceDeLeche, 4);
        Item helado = new Item("Helado de vainilla con dulce de leche", 179, cocina, postres);
        helado.agregarIngredientes(egg3);
        helado.agregarIngredientes(vainilla2);
        helado.agregarIngredientes(leche3);
        helado.agregarIngredientes(azucar3);
        helado.agregarIngredientes(ddl2);

        //Torta de chocolate - esta en menu
        Ingrediente egg5 = new Ingrediente(huevo, 6);
        Ingrediente vainill31 = new Ingrediente(vainilla, 1);
        Ingrediente leche4 = new Ingrediente(leche, 4);
        Ingrediente azucar4 = new Ingrediente(azucar, 4);
        Ingrediente cacao4 = new Ingrediente(cacao, 4);
        Ingrediente harina1 = new Ingrediente(harina, 4);
        Item torta = new Item("Torta de chocolate", 219, cocina, postres);
        torta.agregarIngredientes(egg5);
        torta.agregarIngredientes(vainill31);
        torta.agregarIngredientes(leche4);
        torta.agregarIngredientes(azucar4);
        torta.agregarIngredientes(cacao4);
        torta.agregarIngredientes(harina1);

        //Cheesecake
        Ingrediente queso3 = new Ingrediente(quesoCheescake, 6);
        Ingrediente huevo12 = new Ingrediente(huevo, 1);
        Ingrediente leche5 = new Ingrediente(leche, 4);
        Ingrediente azucar5 = new Ingrediente(azucar, 4);
        Item cheesecake = new Item("Cheesecake", 319, cocina, postres);
        cheesecake.agregarIngredientes(queso3);
        cheesecake.agregarIngredientes(huevo12);
        cheesecake.agregarIngredientes(leche5);
        cheesecake.agregarIngredientes(azucar5);

        /////////////////////////Hamburguesas/////////////////////
        
        Ingrediente carneEdicionEspecial = new Ingrediente(carneEdicion, 1);
        Ingrediente carneDeRes = new Ingrediente(carneVacuna, 1);
        Ingrediente panDeMolde = new Ingrediente(panMolde, 1);
        Ingrediente salsaBarbacoa = new Ingrediente(barbacoa, 1);
        Ingrediente cebollaCaramelizada = new Ingrediente(new Insumo("Cebolla caramelizada", 1, 55), 1);
        Ingrediente quesoEmmental = new Ingrediente(new Insumo("Queso emmental", 1, 80), 1);
        Ingrediente quesocheddar = new Ingrediente(quesoCheddar, 2);

        Item hamburguesaEdicion = new Item("Edicion especial", 199, cocina, hamburguesas);
        hamburguesaEdicion.agregarIngredientes(carneEdicionEspecial);
        hamburguesaEdicion.agregarIngredientes(panDeMolde);

        menu.agregarItems(hamburguesaEdicion);

        // Nuevos Items de Hamburguesas
        Item hamburguesaBBQ = new Item("Hamburguesa BBQ", 399, cocina, hamburguesas);
        hamburguesaBBQ.agregarIngredientes(carneDeRes);
        hamburguesaBBQ.agregarIngredientes(quesocheddar);
        hamburguesaBBQ.agregarIngredientes(panDeMolde);
        hamburguesaBBQ.agregarIngredientes(salsaBarbacoa);

        ///
        //Solo hamburguesa solo queso - esta en menu
        Ingrediente quesoMozza = new Ingrediente(quesoMozzarella, 1);
        Ingrediente pan = new Ingrediente(panHamburguesa, 1);
        Ingrediente carneVaca = new Ingrediente(carneVacuna, 1);
        Item soloQueso = new Item("Hamburguesa solo queso", 199, cocina, hamburguesas);
        soloQueso.agregarIngredientes(quesoMozza);
        soloQueso.agregarIngredientes(pan);
        soloQueso.agregarIngredientes(carneVaca);

        //Hamburguesa doble con cheddar y bacon - esta en menu
        Ingrediente baconI = new Ingrediente(bacon, 2);
        Ingrediente cheddar = new Ingrediente(quesoCheddar, 2);
        Ingrediente pan2 = new Ingrediente(panBrioche, 1);
        Ingrediente carneVacaDobleQueso = new Ingrediente(carneVacuna, 2);
        Item dobleCarne = new Item("Hamburguesa doble con cheddar y bacon", 399, cocina, hamburguesas);
        dobleCarne.agregarIngredientes(baconI);
        dobleCarne.agregarIngredientes(cheddar);
        dobleCarne.agregarIngredientes(pan2);
        dobleCarne.agregarIngredientes(carneVacaDobleQueso);

        //Hamburguesa crispyPollo - esta en menu
        Ingrediente pollo = new Ingrediente(carnePollo, 1);
        Ingrediente bread = new Ingrediente(panMolde, 1);
        Ingrediente tomato = new Ingrediente(tomate, 2);
        Ingrediente lettuce = new Ingrediente(lechuga, 1);
        Ingrediente mayo = new Ingrediente(mayonesa, 2);
        Ingrediente egg = new Ingrediente(huevo, 1);
        Item crispichicken = new Item("Hamburguesa crispyPollo", 499, cocina, hamburguesas);
        crispichicken.agregarIngredientes(pollo);
        crispichicken.agregarIngredientes(bread);
        crispichicken.agregarIngredientes(tomato);
        crispichicken.agregarIngredientes(lettuce);
        crispichicken.agregarIngredientes(mayo);
        crispichicken.agregarIngredientes(egg);
        //Hamburguesa vegetariana - esta en menu
        Ingrediente veggie = new Ingrediente(carneVeggie, 1);
        Ingrediente bread1 = new Ingrediente(panMolde, 1);
        Ingrediente tomato1 = new Ingrediente(tomate, 2);
        Ingrediente lettuce1 = new Ingrediente(lechuga, 3);
        Ingrediente mayo1 = new Ingrediente(mayonesa, 2);
        Ingrediente ketchup1 = new Ingrediente(ketchup, 2);
        Item hamburgVegge = new Item("Hamburguesa vegetariana", 699, cocina, hamburguesas);
        hamburgVegge.agregarIngredientes(veggie);
        hamburgVegge.agregarIngredientes(bread1);
        hamburgVegge.agregarIngredientes(tomato1);
        hamburgVegge.agregarIngredientes(lettuce1);
        hamburgVegge.agregarIngredientes(mayo1);
        hamburgVegge.agregarIngredientes(ketchup1);

        //Hamburguesa doble carne Mixta - esta en menu
        Ingrediente carne = new Ingrediente(carneMixta, 2);
        Ingrediente bread2 = new Ingrediente(panMini, 1);
        Ingrediente tomato2 = new Ingrediente(tomate, 2);
        Ingrediente lettuce2 = new Ingrediente(lechuga, 3);
        Ingrediente mayo2 = new Ingrediente(mayonesa, 2);
        Ingrediente ketchup2 = new Ingrediente(ketchup, 2);
        Ingrediente chedd = new Ingrediente(quesoCheddar, 2);
        Item hamburgdoblecarneMixta = new Item("Hamburguesa doble carne Mixta", 599, cocina, hamburguesas);
        hamburgdoblecarneMixta.agregarIngredientes(carne);
        hamburgdoblecarneMixta.agregarIngredientes(bread2);
        hamburgdoblecarneMixta.agregarIngredientes(tomato2);
        hamburgdoblecarneMixta.agregarIngredientes(lettuce2);
        hamburgdoblecarneMixta.agregarIngredientes(mayo2);
        hamburgdoblecarneMixta.agregarIngredientes(ketchup2);
        hamburgdoblecarneMixta.agregarIngredientes(chedd);

        //Hamburgesa sin gluten - esta en menu
        Ingrediente carne2 = new Ingrediente(carneMixta, 2);
        Ingrediente bread3 = new Ingrediente(panSinGluten, 1);
        Ingrediente tomato3 = new Ingrediente(tomate, 2);
        Ingrediente lettuce3 = new Ingrediente(lechuga, 3);
        Ingrediente mayo3 = new Ingrediente(mayonesa, 2);
        Ingrediente ketchup3 = new Ingrediente(ketchup, 2);
        Ingrediente pepinillo1 = new Ingrediente(pepinillo, 2);
        Item hamburSinGluten = new Item("Hamburgesa sin gluten", 799, cocina, hamburguesas);
        hamburSinGluten.agregarIngredientes(carne2);
        hamburSinGluten.agregarIngredientes(bread3);
        hamburSinGluten.agregarIngredientes(tomato3);
        hamburSinGluten.agregarIngredientes(lettuce3);
        hamburSinGluten.agregarIngredientes(mayo3);
        hamburSinGluten.agregarIngredientes(ketchup3);
        hamburSinGluten.agregarIngredientes(pepinillo1);

        ///////////////////////////////MENU/////////////////////////////////////
      

        /////////////Menu Categorias////////////////////
        menu.agregarCategorias(hamburguesas); 
        menu.agregarCategorias(entradas);
        menu.agregarCategorias(postres);       
        menu.agregarCategorias(bebidas);
        menu.agregarCategorias(cervezas);     
        ////////////////////////////////////////////////////////////////////////////////////
        //////////////Clientes/////////////////////////////
         fachada.AgregarClitenteTipo(new ClienteComun("Comun"));
        fachada.AgregarClitenteTipo(new ClienteDeLaCasa("Cliente de la casa"));
        fachada.AgregarClitenteTipo(new ClienteFrecuente("Cliente Frecuente"));
        fachada.AgregarClitenteTipo(new ClientePreferencial("Cliente Preferencial"));
        fachada.AgregarCliente("1", "Juan Perez", "1", fachada.getListaclientetipos().get(2));//frecuente
        fachada.AgregarCliente("2", "Pedro Castro", "2", fachada.getListaclientetipos().get(0));//comun
        fachada.AgregarCliente("315005", "Joaquin Ferreira", "Joaquin", fachada.getListaclientetipos().get(3));//Preferencial
        fachada.AgregarCliente("241397", "Diego Rodríguez", "Diego", fachada.getListaclientetipos().get(1));//De la casa

        ////////////////////////////////////////////////
        ////////////Dispositivos//////////////////////////
        fachada.AgregarDispositivo(1);
        fachada.AgregarDispositivo(2);
        fachada.AgregarDispositivo(3);
        fachada.AgregarDispositivo(4);
        fachada.AgregarDispositivo(5);//Gestor
        fachada.AgregarDispositivo(6);//Gestor

        //////////////////////////////////////////////////////////////
        
        ////////////////////////////////////////////////////////////
        //Gestores
        fachada.AgregarGestor("cocina", "Gestor cocina", "cocina", cocina);
        fachada.AgregarGestor("cocina2", "Gestor cocina 2", "cocina2", cocina);
        fachada.AgregarGestor("bar", "Gestor bar", "bar", bar);

    }

}
