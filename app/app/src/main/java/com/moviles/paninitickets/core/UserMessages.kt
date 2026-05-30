package com.moviles.paninitickets.core

object UserMessages {

    object App {
        const val NAME = "Panini Tickets"
        const val SUBTITLE = "Gestión de soporte interno"
    }

    object Auth {
        const val TITLE = "Iniciar sesión"
        const val EMAIL_LABEL = "Correo corporativo"
        const val PASSWORD_LABEL = "Contraseña"
        const val SUBMIT = "Ingresar"
        const val EMPTY_FIELDS = "Ingresa tu correo y contraseña para continuar."
        const val FOOTER = "Acceso interno · Equipo de soporte Panini"
    }

    object Tickets {
        const val LIST_TITLE = "Tickets de soporte"
        const val DETAIL_TITLE = "Detalle del ticket"
        const val CREATE_TITLE = "Nuevo ticket"
        const val EMPTY = "No hay tickets registrados todavía."
        const val LOAD_ERROR = "No fue posible cargar los tickets."
        const val PROVIDER_LABEL = "Proveedor"
        const val CATEGORY_LABEL = "Categoría"
        const val PRIORITY_LABEL = "Prioridad"
        const val STATUS_LABEL = "Estado"
        const val CREATED_AT_LABEL = "Creado"
        const val DESCRIPTION_LABEL = "Descripción"
    }

    object Create {
        const val TITLE_LABEL = "Título"
        const val DESCRIPTION_LABEL = "Descripción"
        const val PROVIDER_LABEL = "Proveedor relacionado"
        const val CATEGORY_LABEL = "Categoría"
        const val PRIORITY_LABEL = "Prioridad"
        const val SUBMIT = "Crear ticket"
        const val VALIDATION_ERROR = "Completa título, descripción y proveedor para continuar."
    }

    object Detail {
        const val CHANGE_STATUS = "Cambiar estado"
        const val CHANGE_PRIORITY = "Cambiar prioridad"
    }
}
