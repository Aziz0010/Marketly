-- ============================================================
-- Correction rapide : erreur "Unknown column 'total' in 'field list'"
-- Exécuter ce script une seule fois dans votre base ecommerce_db.
-- Si une ligne provoque "Duplicate column" ou "Nom du champ déjà utilisé", la colonne existe déjà : ignorer.
-- ============================================================

USE ecommerce_db;

-- Ajouter la colonne total si elle manque
ALTER TABLE orders ADD COLUMN total DOUBLE NOT NULL DEFAULT 0;

-- Ajouter la colonne status si elle manque (pour accepter les commandes)
ALTER TABLE orders ADD COLUMN status VARCHAR(20) NULL DEFAULT 'PENDING';
