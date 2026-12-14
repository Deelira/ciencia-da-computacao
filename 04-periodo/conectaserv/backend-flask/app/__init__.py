from flask import Flask, jsonify, request
from flask_cors import CORS
from .config import Config
from .extensions import db

def create_app():
    app = Flask(__name__)
    app.config.from_object(Config)

    CORS(app, resources={r"/api/*": {
        "origins": ["http://localhost:5173", "http://127.0.0.1:5173"],
        "supports_credentials": True,
    }})

    db.init_app(app)

    from . import models
    from .blueprints import auth_bp, servico_bp, contratacao_bp, admin_bp, api_bp
    app.register_blueprint(auth_bp)
    app.register_blueprint(servico_bp)
    app.register_blueprint(contratacao_bp)
    app.register_blueprint(admin_bp)
    app.register_blueprint(api_bp)

    @app.errorhandler(404)
    def not_found(erro):
        if request.path.startswith("/api/"):
            return jsonify({"erro": "Recurso não encontrado."}), 404
        return erro

    @app.context_processor
    def inject_usuario():
        from .services.usuario_service import UsuarioService
        return dict(usuario=UsuarioService().usuario_logado())

    with app.app_context():
        db.create_all()

    return app