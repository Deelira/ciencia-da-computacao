from .auth import auth_bp
from .servico import servico_bp
from .contratacao import contratacao_bp
from .admin import admin_bp
from .api import api_bp

__all__ = ["auth_bp", "servico_bp", "contratacao_bp", "admin_bp", "api_bp"]