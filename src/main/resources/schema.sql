CREATE UNIQUE INDEX IF NOT EXISTS uk_approved_national_id
    ON applications (national_id)
    WHERE status = 'APPROVED';