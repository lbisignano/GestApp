# GestApp

GestApp è un sistema di gestione di dipendenti e progetti aziendali, che sarà sviluppato usando Java con il framework Spring Boot per il backend e SQL per la persistenza dei dati.

## Autore

Il progetto è sviluppato da Leonardo A. Bisignano durante la sua formazione di tirocinio presso Sabanet.

## Prerequisiti

Prima di iniziare, assicurati di avere installato sul computer:

* [Git](https://git-scm.com) - è consigliata fino alla 2.51.0 poiché le vs più recenti non hanno GitFlow
* Java 8

## Istruzioni per avviare

Per avere una copia del progetto è possibile inserire in seguente comando presso la console di Git:
```bash
git clone https://github.com/lbisignano/GestApp.git
```

## Struttura

La repository è strutturata in due branch principali:

1. `main`  che conserva la cronologia dei rilasci 
2. `develop` che funge come ramo per integrare nuove funzionalità tramite merge con sottobranch feature
    - `feature/readme`: il branch iniziale che contiene il solo file README.md
    - `feature/StepR1`: il branch di sviluppo del primo Step del progetto comprendente le classi Persona, Dipendente, Progetto, Assegnazione, GestAppService l'interfaccia Assegnabile e l'enumerazione degli stati del progetto.
    - `feature/StepR2`: il branch che prevede l'aggiunta di nuovi file che rappresentano le eccezioni per dipendente e progetto non trovati e per assegnazioni non valide. Inoltre, modifica ampiamente la codifica delle classi usando le annotazioni di Lombok e il logging nelle funzionalità.
    - `feature/StepR3`: il branch che prevede il testing dei metodi del Service tramite JUnit 5 e l'uso di mockito per simulare la presenza di oggetti i cui campi vengono valorizzati all'occorrenza.