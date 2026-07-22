import type { Request, Response } from 'express';
import { pool } from '../database/db.js';

// Cria a classe do controlador que vai agrupar as funções da consulta médica
export class AppointmentController {
  
  // Função assíncrona para agendar uma nova consulta
  async create(req: Request, res: Response) {
    try {
      const { patient_name, doctor_name, appointment_date } = req.body;

      // Verifica se algum dado obrigatório está faltando
      if (!patient_name || !doctor_name || !appointment_date) {
        return res.status(400).json({ error: 'Todos os campos são obrigatórios.' });
      }

      // Prepara a query SQL para inserir os dados na tabela e retornar a linha inserida
      const query = `
        INSERT INTO appointments (patient_name, doctor_name, appointment_date)
        VALUES ($1, $2, $3)
        RETURNING *;
      `;
      
      const values = [patient_name, doctor_name, appointment_date];

      const result = await pool.query(query, values);

      return res.status(201).json(result.rows[0]);

    } catch (error) {
      console.error(error);
      return res.status(500).json({ error: 'Erro interno ao criar consulta.' });
    }
  }

  // Função assíncrona para listar todas as consultas agendadas
  async index(req: Request, res: Response) {
    try {

      const result = await pool.query('SELECT * FROM appointments ORDER BY appointment_date ASC');

      return res.status(200).json(result.rows);

    } catch (error) {
      console.error(error);
      return res.status(500).json({ error: 'Erro interno ao buscar consultas.' });
    }
  }
}