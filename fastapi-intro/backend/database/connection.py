from motor .motor_asyncio import AsyncIOMototorCliente, AsyncIOMotorDatabase 
from pymongo.server_api import ServerApi
import os
from dotenv import load_dotenv
from typing import Optional

#Cargar variables de entorno
load_dotenv()