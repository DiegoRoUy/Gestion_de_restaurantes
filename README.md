Proyecto: Gestión de Restaurante

En este proyecto tanto el cliente como el sector de cocina podran gestionar los pedidos.
Los clientes podran loguearse, realizar el pedido(agregar o eliminar items),pagar, finalizar servicio y pagar. Esta ventana permanece activa siempre ya que no se permite cerrar 
Los empleados de la cocina/bar podran seleccionar un pedido y realizar todo el proceso hasta finalizar el pedido. En este proceso se le va avisando al cliente en que etapa se encuentra su pedido.

Tecnologías utilizadas
Java, Jswing

Credenciales:

Cliente
Usuario : 241397
Contraseña: Diego

Cocina:
Usuario: cocina
Contraseña: cocina

Bar
Usuario: bar
Contraseña: bar

Capturas

<img width="475" height="348" alt="Login cocina" src="https://github.com/user-attachments/assets/50564975-5ea5-4566-95f3-507d459c82ba" />
<img width="951" height="976" alt="Ventana del cliente sin pedidos" src="https://github.com/user-attachments/assets/5afb2d05-9ad8-4de8-b76c-55ffedc6ae27" />
<img width="940" height="948" alt="Ventana del cliente con pedidos" src="https://github.com/user-attachments/assets/1cf5e78a-db02-40f1-9616-100ef6e5494e" />

<img width="847" height="712" alt="Ventana cocina sin pedidos" src="https://github.com/user-attachments/assets/3752680e-4641-4a9f-ba22-65c81ba7c8c1" />
<img width="843" height="682" alt="Ventana cocina con pedidos" src="https://github.com/user-attachments/assets/58451950-4649-4d9e-a93b-293d84a53db5" />



Funcionalidades
El cliente se loguea.
Selecciona una categoria y se despliega los items de cada categoria permitiendo agregar un comentario.
Una vez agegado el pedido, puede seguir agregando mas items o confirmar pedido. Cuando se confirma el pedido le llega el pedido a la cocina o al bar (depende de la unidad procesadora) y un cocinero lo selecciona.
El cliente puede avanzar hasta pagar o eliminarlo siemrpe y cuando no este en proceso (un cocinero lo este procesando).
Cuando finaliza el servicio y paga el cliente queda deslogueado.
El cocinero/bar se loguea, y le figura los pedidos a tomar o procesar. Estos usuario no se pueden desloguear(cerrar ventana) hasta que finalice el pedido que ya este tomado.


