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
    - `feature/StepR3`: il branch che prevede il testing dei metodi del Service tramite JUnit 5 e l'uso di mockito per simulare la presenza di oggetti i cui campi vengono valorizzati all'occorrenza.\
    -`feature/StepR4`: il branch più corposo del progetto che ha previsto la conversione di GestApp da un progetto Java puro nel framework Spring boot. Il progetto quindi segue una struttura con Controller per esporre le api rest, i DTO per impostare le request con relativa validazione e per le response, un GlobalExceptionHandler per la gestione centralizzata delle eccezioni, repository per effettuare le operazione JPA come query e native sul database, sia reale che in memoria utilizzabili cambiando il profilo in application.properties.
    - `feature/StepR5`: questo branch si occupa dell'impplementazìone di due Design Pattern - Strategy e Adapter. Il primo è stato necessario per dare la possibilità di definire più strategie di stampare il report, invece di appesantire il codice del service a causa di future aggiunte. Il secondo ha permesso la definizione di un nuovo dipendente in formato csv con differenze nei campi. 
      In step precedenti è stato applicato il design patter Builder sulle classi Dipendente, Progetto, Assegnazione e relativi DTO, che ha sensibilmente migliorato la leggibilità nella creazione di oggetti. 
 - `feature/StepR6\`: questo branch si occupa dell'implementazione di Spring Security e in particolare Basic Auth per poter definire ruoli di utenti con le relative credenziali e la Security Filter Chain per definire a quale tipologia di metodo http ha accesso lo specifico utente.  In questo step è stata usata Basic Auth che presenta delle differenze con altri approcci:
   -  nel Basic Auth le credenziali, codificate in base64, vengono inviate ogni volta nell'header http della richiesta e sono le stesse finchè non vengono modificate. La codifica in Base64 è facilmente reversibile, rendendo l'approccio molto debole in ambito di sicurezza se non si adotta HTTPS. Questo approccio è indicato per essere utilizzato solo per prototipi o mockup.
   -  X Auth Token prevede al momento di effettuare l'accesso, la generazione di un token di sessione che utilizza poi per le successive richieste. E' un metodo obsoleto e indicato solo per ambienti interni sicuri. E' usato principalmente per proteggere architetture a microservizi e login tramite provider esterni.
   - OAuth2 consente a una web app (client) di ottenere accesso limitato a un servizio HTTP per conto di un utente (resource owner) senza che quest'ultimo debba condividere direttamente username e password con il client. Il client infatti reindirizza a un Authorization Server che autentica l'utente ed emette gli access token. Infine, il resource server (backend della web app) espone i dati protetti e valida i token ricevuti. Tra i lati negativi di questo approccio vi è la dipendenza da un authorization server che se è offline o rallentato impedisce nuovi login, e una complessità di realizzazione molto più elevata rispetto agli approcci precedenti.


    