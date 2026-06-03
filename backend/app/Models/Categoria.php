<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Categoria extends Model
{
    protected $table = 'categorias';
    protected $primaryKey = 'nombre';
    public $incrementing = false;       // PK no es autoincremental
    protected $keyType = 'string';      // PK es string
    protected $fillable = ['nombre'];

    public function eventos()
    {
        return $this->hasMany(Evento::class, 'categoria_nombre', 'nombre');
    }
}
