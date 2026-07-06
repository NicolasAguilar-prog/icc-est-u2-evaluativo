package controllers;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.TicketSoporte;

public class TicketController {
  public Set<TicketSoporte> filtrarYOrdenarTickets(List<TicketSoporte> tickets, int prioridadMinima) {
    Set<TicketSoporte> ticketsito = new TreeSet<>((t1, t2) -> {

      if (t1.getCodigo().equalsIgnoreCase(t2.getCodigo()) && t1.getPrioridad() == t2.getPrioridad()) {
        return 0;
      }

      int compE = Integer.compare(t2.getPrioridad(), t1.getPrioridad());
      if (compE != 0) {
        return compE;
      }

      return t1.getTecnico().compareToIgnoreCase(t2.getTecnico());

    });

    for (TicketSoporte ticketSoporte : ticketsito) {
      if (ticketSoporte.getPrioridad() >= prioridadMinima) {
        ticketsito.add(ticketSoporte);
      }
    }

    return ticketsito;
  }

  public Map<String, Set<String>> agruparCodigosPorPrioridad(List<TicketSoporte> TicketSoporte) {
    Map<String, Set<String>> mapa = new TreeMap<>();
    Set<String> set = new TreeSet<>();
    mapa.put("ALTA", null);
    mapa.put("BAJA", null);
    mapa.put("MEDIA", null);

    // Me falta la logica de como aislar el TK-

    for (TicketSoporte ticketSoporte2 : TicketSoporte) {
      if (ticketSoporte2.getPrioridad() >= 4) {
        // Se lo agrega a las key de alta
        set.add(ticketSoporte2.getCodigo().strip());
        mapa.putIfAbsent("ALTA", set);
      }
      if (ticketSoporte2.getPrioridad() == 1) {
        // Se lo agrega a las key de baja
        set.add(ticketSoporte2.getCodigo());
        mapa.putIfAbsent("BAJA", set);
      }
      if (ticketSoporte2.getPrioridad() == 2 || ticketSoporte2.getPrioridad() == 3) {
        // Se lo agrega a las key de media
        set.add(ticketSoporte2.getCodigo());
        mapa.putIfAbsent("MEDIA", set);
      }

    }
    return mapa;
  }

}
