package ma.projet.restclient.adapter;

import ma.projet.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ma.projet.restclient.entities.Compte;

/**
 * Adaptateur RecyclerView pour l'affichage des comptes bancaires.
 */
public class CompteAdapter extends RecyclerView.Adapter<CompteAdapter.VueCompte> {

    // Interfaces de callback pour les actions
    public interface OnDeleteClickListener {
        void onDeleteClick(Compte compte);
    }

    public interface OnUpdateClickListener {
        void onUpdateClick(Compte compte);
    }

    private List<Compte> listeComptes = new ArrayList<>();
    private OnDeleteClickListener onDeleteClickListener;
    private OnUpdateClickListener onUpdateClickListener;
    private final NumberFormat formateurMonetaire;

    public CompteAdapter() {
        this.formateurMonetaire = NumberFormat.getCurrencyInstance(new Locale("fr", "MA"));
    }

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.onDeleteClickListener = listener;
    }

    public void setOnUpdateClickListener(OnUpdateClickListener listener) {
        this.onUpdateClickListener = listener;
    }

    @NonNull
    @Override
    public VueCompte onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vue = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_compte, parent, false);
        return new VueCompte(vue);
    }

    @Override
    public void onBindViewHolder(@NonNull VueCompte holder, int position) {
        Compte compte = listeComptes.get(position);
        holder.afficher(compte);
    }

    @Override
    public int getItemCount() {
        return listeComptes.size();
    }

    /**
     * Met à jour la liste des comptes.
     */
    public void setComptes(List<Compte> nouveauxComptes) {
        this.listeComptes = nouveauxComptes != null ? nouveauxComptes : new ArrayList<>();
        notifyDataSetChanged();
    }

    /**
     * Ajoute un compte à la liste.
     */
    public void ajouterCompte(Compte compte) {
        listeComptes.add(compte);
        notifyItemInserted(listeComptes.size() - 1);
    }

    /**
     * Retire un compte de la liste.
     */
    public void retirerCompte(Compte compte) {
        int position = listeComptes.indexOf(compte);
        if (position >= 0) {
            listeComptes.remove(position);
            notifyItemRemoved(position);
        }
    }

    // ============ VUE HOLDER ============

    class VueCompte extends RecyclerView.ViewHolder {
        private final TextView tvNumero, tvMontant, tvCategorie, tvDateOuverture;
        private final ImageButton btnSupprimer, btnModifier;

        VueCompte(@NonNull View itemView) {
            super(itemView);
            tvNumero = itemView.findViewById(R.id.tvId);
            tvMontant = itemView.findViewById(R.id.tvSolde);
            tvCategorie = itemView.findViewById(R.id.tvType);
            tvDateOuverture = itemView.findViewById(R.id.tvDate);
            btnSupprimer = itemView.findViewById(R.id.btnDelete);
            btnModifier = itemView.findViewById(R.id.btnEdit);
        }

        void afficher(Compte compte) {
            tvNumero.setText(String.format("N° %d", compte.getId()));
            tvMontant.setText(formateurMonetaire.format(compte.getSolde()));
            tvCategorie.setText(compte.getType());
            tvDateOuverture.setText(compte.getDateCreation());

            btnSupprimer.setOnClickListener(v -> {
                if (onDeleteClickListener != null) {
                    onDeleteClickListener.onDeleteClick(compte);
                }
            });

            btnModifier.setOnClickListener(v -> {
                if (onUpdateClickListener != null) {
                    onUpdateClickListener.onUpdateClick(compte);
                }
            });
        }
    }
}