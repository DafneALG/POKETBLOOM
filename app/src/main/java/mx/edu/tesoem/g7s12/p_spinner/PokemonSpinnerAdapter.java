package mx.edu.tesoem.g7s12.p_spinner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

/** Adapter con vista de selección y fila desplegable distintas, recicladas por Spinner. */
public final class PokemonSpinnerAdapter extends ArrayAdapter<Pokemon> {
    private final LayoutInflater inflater;
    public PokemonSpinnerAdapter(@NonNull Context context, @NonNull List<Pokemon> items) {
        super(context, R.layout.item_spinner_seleccion, items);
        inflater = LayoutInflater.from(context);
    }

    @NonNull @Override public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        TextView text = (TextView) (convertView == null
                ? inflater.inflate(R.layout.item_spinner_seleccion, parent, false) : convertView);
        Pokemon p = getItem(position);
        text.setText(p == null ? "" : p.esMarcador() ? p.getNombre()
                : p.getNumeroFormateado() + "  ·  " + p.getNombre());
        return text;
    }
    @Override public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
        View item = convertView == null
                ? inflater.inflate(R.layout.item_spinner_lista, parent, false) : convertView;
        TextView name = item.findViewById(R.id.nombreFila);
        TextView tipo = item.findViewById(R.id.tiposFila);
        Pokemon p = getItem(position);
        if (p == null || p.esMarcador()) {
            name.setText(p == null ? "" : p.getNombre());
            tipo.setVisibility(View.GONE);
        } else {
            name.setText(p.getNumeroFormateado() + "   " + p.getNombre());
            tipo.setText(String.join("  ·  ", p.getTipos()));
            tipo.setVisibility(View.VISIBLE);
        }
        return item;
    }
    @Override public boolean isEnabled(int position) { return position != 0; }
    @Override public boolean areAllItemsEnabled() { return false; }
}
