package com.example.listatareas;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.List;

public class AdapterItem extends BaseAdapter {
    private Context context;
    private List<item> Tareas;

    public AdapterItem(Context _context, List<item> _Tareas){
        this.context=_context;
        this.Tareas=_Tareas;
    }
    @Override
    public int getCount() {
        return this.Tareas.size();
    }

    @Override
    public Object getItem(int position) {
        return this.Tareas.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup  parent) {
        View view = convertView;
        if(view ==null){
        LayoutInflater layoutInflater = LayoutInflater.from(this.context);
        view = layoutInflater.inflate(R.layout.lista_tareas,parent,false);
        }
        item tareaActual =Tareas.get(position);

        TextView TxtTarea= view.findViewById(R.id.textTarea);
        TextView Txthora = view.findViewById(R.id.texthora);
        Button btnEditar =view.findViewById(R.id.btnAgregar);
        Button btnEliminar = view.findViewById(R.id.btnEliminar);

        TxtTarea.setText(tareaActual.getName());
        Txthora.setText(tareaActual.getHora());

        btnEditar.setOnClickListener(new View.OnClickListener(){
            @Override

        public void onClick (View v){
            EditItem(position);
        }
        });


        return view;
    }

    public void EditItem(int pos){
        item  item;
        item = (item) getItem(pos);


        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Editar");

        final EditText _tarea = new EditText(context);
        final EditText _hora = new EditText(context);
       _tarea .setText(item.getName());
        _hora.setText(item.getHora());
        builder.setView(_tarea);
        builder.setView(_hora);



builder.setPositiveButton("Guardar", ((dialog, which) -> {
        item.setName(_tarea.getText().toString());
        item.setHora(_hora.getText().toString());
        notifyDataSetChanged();
    }));
builder.setNegativeButton("Cancelar", ((dialog, which) -> dialog.dismiss()));
builder.show();
}
public void removeItem(int pos){
        Tareas.remove(pos);
        notifyDataSetChanged();
}
}