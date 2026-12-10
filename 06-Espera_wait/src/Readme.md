# Activitat 06: Espera wait

## Preguntes teòriques

### 1. Per què s'atura l'execució al cap d'un temps?
Perquè el programa es queda encallat (en `wait()`). Com que hi ha 10 assistents i només 5 places, l'esdeveniment s'omple de seguida. Els 5 que no tenen plaça intenten reservar i es queden esperant al `wait()`. Després, als 5 que sí que tenen plaça els acaba tocant per atzar tornar a reservar en lloc de cancel·lar, i també es queden bloquejats al `wait()`. Al final estan els 10 fils aturats esperant que algú cancel·li, però com que no queda ningú actiu per fer el `notifyAll()`, el programa no avança més.


### 2. Què passaria si en lloc d'una probabilitat de 50%-50% fora de 70% (ferReserva) - 30% (cancel·lar)? I si foren al revés les probabilitats?

* **Amb 70% reservar - 30% cancel·lar:** Les 5 places s'omplen gairebé al segon i el programa **s'encalla molt més ràpid**. Com que gairebé sempre intenten reservar, els fils que ja tenen plaça cauen al `wait()` de seguida abans que ningú cancel·li.

```java
if (random.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}


Assistent-2 ha fet una reserva. Places disponibles: 4
Assistent-0 ha fet una reserva. Places disponibles: 3
Assistent-5 ha fet una reserva. Places disponibles: 2
Assistent-1 ha fet una reserva. Places disponibles: 1
Assistent-8 ha fet una reserva. Places disponibles: 0
Assistent-8 ha cancel·lat una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0


Amb 30% reservar - 70% cancel·lar: El programa aguanta molta més estona funcionant perquè s'alliberen places tot el temps i surten molts missatges d'error perquè intenten cancel·lar sense tenir reserva. Tot i això, al cap d'una estona s'acaba encallant igual quan coincideixen tots intentant reservar.

```


### 3. Per què creus que fa falta la llista i no valdria només amb una variable sencera de reserves?
Perquè si només tinguéssim un número (`int`), qualsevol assistent que no tingués reserva podria cancel·lar la plaça d'un altre company. Amb la llista podem comprovar amb `contains()` si aquell assistent concret realment té una reserva feta abans de deixar-lo cancel·lar.