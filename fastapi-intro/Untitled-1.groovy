# Diagrama Entidad-Relación - Sistema de Evaluación de Prototipos
```mermaid
%%{init: {'theme':'base', 'themeVariables': { 'primaryColor':'#ffffff','primaryTextColor':'#000000','primaryBorderColor':'#333333','lineColor':'#333333','secondaryColor':'#f5f5f5','tertiaryColor':'#ffffff','background':'#ffffff','mainBkg':'#ffffff','secondBkg':'#f5f5f5','border1':'#333333','border2':'#666666'}}}%%
erDiagram
    TIPOS_PROTOTIPOS ||--o{ PROYECTOS : "clasifica"
    PROYECTOS ||--o{ EVALUACIONES : "recibe"
    JUECES ||--o{ EVALUACIONES : "realiza"
    PROYECTOS ||--o{ INTEGRANTES : "tiene"

    TIPOS_PROTOTIPOS {
        int id_tipo PK
        string nombre_tipo "UNIQUE, NOT NULL"
        string descripcion
    }

    PROYECTOS {
        int id_proyecto PK
        string nombre_proyecto "NOT NULL"
        int id_tipo FK "NOT NULL"
        string descripcion
        date fecha_registro
        string estado "DEFAULT Activo"
    }

    INTEGRANTES {
        int id_integrante PK
        int id_proyecto FK "NOT NULL"
        string nombre_completo "NOT NULL"
        string email
        string rol
    }

    JUECES {
        int id_juez PK
        string nombre_completo "NOT NULL"
        string email
        string especialidad
        string telefono
    }

    EVALUACIONES {
        int id_evaluacion PK
        int id_proyecto FK "NOT NULL"
        int id_juez FK "NOT NULL"
        decimal puntaje "NOT NULL, CHECK 0-100"
        text comentarios
        datetime fecha_evaluacion "DEFAULT NOW"
        string UNIQUE "id_proyecto, id_juez"
    }
```