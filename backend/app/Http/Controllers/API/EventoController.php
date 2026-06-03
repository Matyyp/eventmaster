<?php
namespace App\Http\Controllers\API;

use App\Http\Controllers\Controller;
use App\Models\Evento;
use Illuminate\Http\Request;

class EventoController extends Controller
{
    public function index()
    {
        return response()->json(Evento::with('categoria')->get(), 200);
    }

    public function store(Request $request)
    {
        $request->validate([
            'titulo'           => 'required|string|max:200',
            'descripcion'      => 'required|string',
            'categoria_nombre' => 'required|exists:categorias,nombre',
            'prioridad'        => 'in:Alta,Media,Baja',
            'completada'       => 'boolean',
        ]);

        $evento = Evento::create($request->only([
            'titulo', 'descripcion', 'categoria_nombre', 'prioridad', 'completada'
        ]));

        return response()->json($evento->load('categoria'), 201);
    }

    public function show(int $id)
    {
        $evento = Evento::with('categoria')->find($id);

        if (!$evento) {
            return response()->json(['mensaje' => 'Evento no encontrado'], 404);
        }

        return response()->json($evento, 200);
    }

    public function update(Request $request, int $id)
    {
        $evento = Evento::find($id);

        if (!$evento) {
            return response()->json(['mensaje' => 'Evento no encontrado'], 404);
        }

        $request->validate([
            'titulo'           => 'sometimes|string|max:200',
            'descripcion'      => 'sometimes|string',
            'categoria_nombre' => 'sometimes|exists:categorias,nombre',
            'prioridad'        => 'sometimes|in:Alta,Media,Baja',
            'completada'       => 'sometimes|boolean',
        ]);

        $evento->update($request->only([
            'titulo', 'descripcion', 'categoria_nombre', 'prioridad', 'completada'
        ]));

        return response()->json($evento->load('categoria'), 200);
    }

    public function destroy(int $id)
    {
        $evento = Evento::find($id);

        if (!$evento) {
            return response()->json(['mensaje' => 'Evento no encontrado'], 404);
        }

        $evento->delete();
        return response()->json(['mensaje' => 'Evento eliminado'], 200);
    }
}