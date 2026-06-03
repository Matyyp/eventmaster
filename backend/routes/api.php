<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\API\CategoriaController;
use App\Http\Controllers\API\EventoController;

Route::apiResource('categorias', CategoriaController::class)->except(['update']);
Route::apiResource('eventos', EventoController::class);