
# Debe crear un archivo .env con los siguientes datos:
    - BACKEND_TOKEN:{{TOKEN}}
    - BACKEND_URL:{{TOKEN}}
    - ENVIA_TOKEN:{{TOKEN}}
    - ENVIA_URL:{{TOKEN}}

# Si la API de envia.com no esta funcionando, las paqueterias seran DHL y Estafeta para envios nacionales y UPS para internacionales

# El Tipo de moneda dependera del pais de origen, si no esta en la lista de soportados, automaticamente mostrara USD (Basado en los paises de Envia.com)
    US- United States
    MX- Mexico
    CA- Canada
    CO- Colombia
    GT- Guatemala
    CL- Chile