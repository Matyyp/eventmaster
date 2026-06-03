<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Evento extends Model
{
    protected $table = 'eventos';
    protected $fillable = [
        'titulo',
        'descripcion',
        'categoria_nombre',
        'prioridad',
        'completada'
    ];

    protected $casts = [
        'completada' => 'boolean',  // Laravel lo maneja como bool
    ];

    public function categoria()
    {
        return $this->belongsTo(Categoria::class, 'categoria_nombre', 'nombre');
    }
}