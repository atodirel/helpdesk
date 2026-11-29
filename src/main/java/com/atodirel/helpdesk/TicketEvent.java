///**
// * @author atodirel
// * @since 11/29/2026
// */
//public sealed interface TicketEvent permits Created, Assigned, Resolved, Reopened {
//}
//
//record Created(long ticketId, String title) implements TicketEvent {}
//record Assigned(long ticketId, long agentId) implements TicketEvent {}
//record Resolved(long ticketId, String resolution) implements TicketEvent {}
//record Reopened(long ticketId, String reason) implements TicketEvent {}
//
//static String describeEvent(TicketEvent event) {
//    return switch (event) {
//        case Created c -> "Ticket created: " + c.title();
//        case Assigned a -> "Ticket assigned to agent: " + a.agentId();
//        case Resolved r -> "Ticket resolved with resolution: " + r.resolution();
//    };
//}
//
//public static void main(String[] args) {
//    List<TicketEvent> events = List.of(
//            new Created(1, "Issue with login"),
//            new Assigned(1, 42),
//            new Resolved(1, "Password reset")
//    );
//    events.forEach(e -> System.out.println(describeEvent(e)));
//}