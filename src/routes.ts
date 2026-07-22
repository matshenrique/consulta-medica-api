import { Router } from 'express';
import { AppointmentController } from './controllers/AppointmentController.js';

// Instancia o Router para podermos definir os caminhos da API
const routes = Router();
const appointmentController = new AppointmentController();

// Define a rota POST ('/appointments') que chama a função 'create' do controlador
routes.post('/appointments', appointmentController.create);

// Define a rota GET ('/appointments') que chama a função 'index' do controlador
routes.get('/appointments', appointmentController.index);

export { routes };