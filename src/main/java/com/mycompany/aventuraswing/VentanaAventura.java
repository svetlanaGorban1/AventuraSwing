/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.aventuraswing;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author damt110
 */
public class VentanaAventura extends javax.swing.JFrame {

    /**
     * Creates new form VentanaAventura
     */
    private Jugador jugador;
    private Enemigo orco;
    private Enemigo goblin;
    private Enemigo jefe;
    private Arma arma;
    private int numeroEnemigosDerrotados;
    private Escena entradaDeLaCueva;
    private Escena galeriaOscura;
    private Escena salaDelLago;
    private Escena puenteRoto;
    private Escena camaraFinal;
    private Escena escenaActual;

    Random r = new Random();

    public VentanaAventura() {
        initComponents();

        jButtonAtacar.setIcon(new ImageIcon(getClass().getResource("/imagenes/atacar.png")));
        jButtonEste.setIcon(new ImageIcon(getClass().getResource("/imagenes/right.png")));
        jButtonNorte.setIcon(new ImageIcon(getClass().getResource("/imagenes/up.jpg")));
        jButtonOeste.setIcon(new ImageIcon(getClass().getResource("/imagenes/left.png")));
        jButtonReiniciar.setIcon(new ImageIcon(getClass().getResource("/imagenes/undo.png")));
        jButtonSur.setIcon(new ImageIcon(getClass().getResource("/imagenes/dawn.jpg")));
        jButtonCurar.setIcon(new ImageIcon(getClass().getResource("/imagenes/bottle.png")));

        jLabelIconJugador.setIcon(new ImageIcon(getClass().getResource("/imagenes/icon_jugador.png")));
        jLabelIconVidaJugador.setIcon(new ImageIcon(getClass().getResource("/imagenes/icon_vida.png")));
        jLabelIconArma.setIcon(new ImageIcon(getClass().getResource("/imagenes/icon_espada.png")));
        jLabelIconVidaEnemigo.setIcon(new ImageIcon(getClass().getResource("/imagenes/icon_vida.png")));
        jLabelIconEnemigo.setText("");

        orco = new Orco("Orco", 8, 75, 100);
        jefe = new jefeFinal("Jefe", 7, 80, 150);
        goblin = new Goblin("Goblin", 6, 75, 100);

        arma = new Arma("Espada larga", 7);

        jugador = new Jugador("Arin", arma, 78, 100);

        entradaDeLaCueva = new Escena("Entrada de la cueva", "Estas en la entrada de una cueva. Una corriente fría sale del interior.\n"
                + "Unsendero oscuro continúa hacia el norte.\n"
                + "Al este escuchas el sonido del agua.", true, "/imagenes/entrada_cueva.png");
        galeriaOscura = new Escena("Galería oscura", "La luz desaparece casi por completo. Escuchas pasos rápidos entre las rocas.",
                goblin, false, "/imagenes/galiria_oscura.jpg");
        salaDelLago = new Escena("Sala del lago", "Un lago subterráneo refleja una luz azulada. El lugar parece tranquilo.",
                false, "/imagenes/lago.jpg");
        puenteRoto = new Escena("Puente roto", "Un puente de piedra cruza un abismo. Algo grande bloquea el paso.", orco,
                false, "/imagenes/galiria_oscura.jpg");
        camaraFinal = new Escena("Camara final", "Una puerta antigua se abre lentamente."
                + " En el centro de la sala aparece el enemigo final.", jefe, false, "/imagenes/galiria_oscura.jpg");

        escenaActual = entradaDeLaCueva;
        jLabelImagen.setIcon(new ImageIcon(getClass().getResource("/imagenes/entrada_cueva.jpg")));

        String textHistoriaInicial = escenaActual.getDescripcion();

        jTextAreaHistoria.append(textHistoriaInicial);
        actualizarEstados();
        opcionBtn();
    }

    //método de ataque. El jugador ataca primero, luego el enemigo
    public void atacar() {
        Enemigo enemigo = escenaActual.getEnemigo();
        int danioJugador = jugador.atacar();
        if (enemigo instanceof Defenible) {
            Defenible defensa = (Defenible) enemigo;
            danioJugador = defensa.modificarDanioRecibido(danioJugador);
        }
        if (enemigo.isDerrotado() == false) {
            enemigo.restarHP(danioJugador);
            String textHistoriaJugador = "\nHas atacado al " + enemigo.getTipo() + " y le has hecho " + danioJugador + " puntos de daño";
            jTextAreaHistoria.append(textHistoriaJugador);
            if (enemigo.getVida() == 0) {
                enemigo.setDerrotado(true);
                numeroEnemigosDerrotados++;
                if (enemigo.getTipo().equalsIgnoreCase("jefe")) {
                    JOptionPane.showMessageDialog(this, "Has ganado la aventura", "", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Enemigo has derrotado", "Informacion", JOptionPane.INFORMATION_MESSAGE);
                }

            } else if (enemigo.getVida() > 0) {
                int danioMonstruo = enemigo.atacar();
                jugador.restarHP(danioMonstruo);
                String textHistoriaEnemigo = "\nEl enemigo te ataca y te hace " + danioMonstruo + " puntos de daño";
                jTextAreaHistoria.append(textHistoriaEnemigo);
                if (jugador.getVida() == 0) {
                    JOptionPane.showMessageDialog(this, "GAME OVER", "", JOptionPane.INFORMATION_MESSAGE);
                    opcionBtn();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Enemigo es derrotado", "", JOptionPane.INFORMATION_MESSAGE);
        }
        actualizarEstados();
    }

    //método que añade 2 puntos de vida
    public void curar() {
        jugador.sumarHP(2);
        String textHistoriaCurar = "\nTe curas 2 puntos y ahora tienes " + jugador.getVida();
        jTextAreaHistoria.append(textHistoriaCurar);
        actualizarEstados();
    }

    //opciones para cambiar la visibilidad de los botones según la escena actual
    public void opcionBtn() {
        if (escenaActual == entradaDeLaCueva) {
            jButtonAtacar.setEnabled(false);
            jButtonEste.setEnabled(true);
            jButtonNorte.setEnabled(true);
            jButtonOeste.setEnabled(false);
            jButtonReiniciar.setEnabled(false);
            jButtonSur.setEnabled(false);
            jButtonCurar.setEnabled(false);
        } else if (escenaActual == galeriaOscura) {
            jButtonAtacar.setEnabled(true);
            jButtonEste.setEnabled(false);
            jButtonNorte.setEnabled(true);
            jButtonOeste.setEnabled(false);
            jButtonReiniciar.setEnabled(false);
            jButtonSur.setEnabled(true);
            jButtonCurar.setEnabled(false);
        } else if (escenaActual == salaDelLago) {
            jButtonAtacar.setEnabled(false);
            jButtonEste.setEnabled(false);
            jButtonNorte.setEnabled(true);
            jButtonOeste.setEnabled(true);
            jButtonReiniciar.setEnabled(false);
            jButtonSur.setEnabled(false);
            jButtonCurar.setEnabled(true);
        } else if (escenaActual == puenteRoto) {
            jButtonAtacar.setEnabled(true);
            jButtonEste.setEnabled(false);
            jButtonNorte.setEnabled(true);
            jButtonOeste.setEnabled(false);
            jButtonReiniciar.setEnabled(false);
            jButtonSur.setEnabled(true);
            jButtonCurar.setEnabled(false);
        } else if (escenaActual == camaraFinal) {
            jButtonAtacar.setEnabled(true);
            jButtonEste.setEnabled(false);
            jButtonNorte.setEnabled(false);
            jButtonOeste.setEnabled(false);
            jButtonReiniciar.setEnabled(true);
            jButtonSur.setEnabled(false);
            jButtonCurar.setEnabled(false);
        }
        if (jugador.getVida() == 0) {
            jButtonAtacar.setEnabled(false);
            jButtonEste.setEnabled(false);
            jButtonNorte.setEnabled(false);
            jButtonOeste.setEnabled(false);
            jButtonReiniciar.setEnabled(true);
            jButtonSur.setEnabled(false);
            jButtonCurar.setEnabled(false);
        }
    }

    //el método reemplaza los campos de información con bloques vacíos
    public void limpiarTodo() {
        jLabelArma.setText("");
        jLabelEnemigo.setText("");
        jLabelEscena.setText("");
        jLabelIconEnemigo.setIcon(null);
        jLabelIconEscena.setIcon(null);
        jLabelIconVidaEnemigo.setIcon(null);
        jLabelImagen.setText("");
        jLabelNombre.setText("");
        jLabelVida.setText("");
    }

    //método reemplaza las etiquetas con los datos actuales y cambia la imagen según la escena
    public void actualizarEstados() {
        limpiarTodo();
        jLabelNombre.setText(jugador.getNombre());
        jLabelVida.setText(Integer.toString(jugador.getVida()));
        jLabelArma.setText(jugador.getArma().getTipo());
        if (escenaActual.getEnemigo() == null) {
            jLabelEnemigo.setText("");
            jLabelVidaEnemigo.setText("");
            jLabelIconEnemigo.setIcon(null);
        } else {
            jLabelEnemigo.setText(escenaActual.getEnemigo().getTipo());
            jLabelVidaEnemigo.setText(Integer.toString(escenaActual.getEnemigo().getVida()));
        }
        jLabelEscena.setText(escenaActual.getNombre());

        if (escenaActual == entradaDeLaCueva) {
            jLabelImagen.setIcon(new ImageIcon(getClass().getResource("/imagenes/entrada_cueva.jpg")));
            jLabelIconEnemigo.setIcon(null);
        } else if (escenaActual == galeriaOscura) {
            jLabelImagen.setIcon(new ImageIcon(getClass().getResource("/imagenes/galeria_oscura.jpg")));
            jLabelIconEnemigo.setIcon(new ImageIcon(getClass().getResource("/imagenes/icon_goblin.png")));
        } else if (escenaActual == puenteRoto) {
            jLabelImagen.setIcon(new ImageIcon(getClass().getResource("/imagenes/puente.jpg")));
            jLabelIconEnemigo.setIcon(new ImageIcon(getClass().getResource("/imagenes/icon_orc.png")));
        } else if (escenaActual == salaDelLago) {
            jLabelImagen.setIcon(new ImageIcon(getClass().getResource("/imagenes/lago.jpg")));
            jLabelIconEnemigo.setIcon(null);
        } else if (escenaActual == camaraFinal) {
            jLabelImagen.setIcon(new ImageIcon(getClass().getResource("/imagenes/camara_final.jpg")));
            jLabelIconEnemigo.setIcon(new ImageIcon(getClass().getResource("/imagenes/icon_jefe.png")));
        }
    }

    public void escenaNorte() {
        limpiarTodo();
        if (escenaActual == entradaDeLaCueva) {
            escenaActual = galeriaOscura;
        } else if (escenaActual == galeriaOscura) {
            escenaActual = puenteRoto;
        } else if (escenaActual == salaDelLago) {
            escenaActual = puenteRoto;
        } else if (escenaActual == puenteRoto) {
            escenaActual = camaraFinal;
        }
        opcionBtn();
        anadirHistoria();
        actualizarEstados();
    }

    //agrega una descripción de cada escena al texto de la historia
    public void anadirHistoria() {
        String textHistoria = "\n" + escenaActual.getDescripcion();
        jTextAreaHistoria.append(textHistoria);
        escenaActual.setVisitada(true);
    }

    public void escenaEste() {
        limpiarTodo();
        if (escenaActual == entradaDeLaCueva) {
            escenaActual = salaDelLago;
        }
        anadirHistoria();
        opcionBtn();
        actualizarEstados();
    }

    public void escenaSur() {
        limpiarTodo();
        if (escenaActual == galeriaOscura) {
            escenaActual = entradaDeLaCueva;
        } else if (escenaActual == puenteRoto) {
            escenaActual = galeriaOscura;
        }
        anadirHistoria();
        opcionBtn();
        actualizarEstados();
    }

    public void escenaOeste() {
        limpiarTodo();
        if (escenaActual == salaDelLago) {
        }
        anadirHistoria();
        opcionBtn();
        actualizarEstados();
    }

    //agrega el nombre del jugador, el número de enemigos eliminados y la vida actual al archivo.
    public void rancarEnFichero() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("ranking.txt"))) {
            bw.write(jugador.getNombre() + ";" + numeroEnemigosDerrotados + ";" + jugador.getVida());
            bw.newLine();
        } catch (FileNotFoundException fn) {
            System.out.println("No se encuentra el fichero");
        } catch (IOException io) {
            System.out.println("Error de E/S");
        }
    }

    //restablece la salud del jugador y de los enemigos a sus valores iniciales y cambia la escena a la inicial
    public void reiniciar() {
        orco.setVida(75);
        jefe.setVida(80);
        goblin.setVida(75);
        jugador.setVida(78);
        escenaActual = entradaDeLaCueva;
        jButtonAtacar.setEnabled(false);
        jButtonEste.setEnabled(true);
        jButtonNorte.setEnabled(true);
        jButtonOeste.setEnabled(false);
        jButtonReiniciar.setEnabled(true);
        jButtonSur.setEnabled(false);
        jButtonCurar.setEnabled(false);
        jLabelIconEnemigo.setIcon(null);

        anadirHistoria();
        actualizarEstados();
        opcionBtn();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelImagen = new javax.swing.JLabel();
        jButtonNorte = new javax.swing.JButton();
        jButtonSur = new javax.swing.JButton();
        jButtonEste = new javax.swing.JButton();
        jButtonOeste = new javax.swing.JButton();
        jButtonAtacar = new javax.swing.JButton();
        jButtonCurar = new javax.swing.JButton();
        jButtonReiniciar = new javax.swing.JButton();
        jButtonRancar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabelVidaJugador = new javax.swing.JLabel();
        jLabelIconArma = new javax.swing.JLabel();
        jLabelArmaJugador = new javax.swing.JLabel();
        jLabelIconEnemigo = new javax.swing.JLabel();
        jLabelEnemigoInfo = new javax.swing.JLabel();
        jLabelIconVidaEnemigo = new javax.swing.JLabel();
        jLabelVidaEnemigoInfo = new javax.swing.JLabel();
        jLabelIconEscena = new javax.swing.JLabel();
        jLabelEscenaInfo = new javax.swing.JLabel();
        jLabelVida = new javax.swing.JLabel();
        jLabelArma = new javax.swing.JLabel();
        jLabelEnemigo = new javax.swing.JLabel();
        jLabelNombre = new javax.swing.JLabel();
        jLabelEscena = new javax.swing.JLabel();
        jLabelVidaEnemigo = new javax.swing.JLabel();
        jLabelIconJugador = new javax.swing.JLabel();
        jLabelJugadorNombre = new javax.swing.JLabel();
        jLabelIconVidaJugador = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaHistoria = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aventura conversacional gráfica");
        setMaximumSize(null);
        setPreferredSize(new java.awt.Dimension(1300, 900));

        jButtonNorte.setText("Norte");
        jButtonNorte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonNorteActionPerformed(evt);
            }
        });

        jButtonSur.setText("Sur");
        jButtonSur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSurActionPerformed(evt);
            }
        });

        jButtonEste.setText("Este");
        jButtonEste.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEsteActionPerformed(evt);
            }
        });

        jButtonOeste.setText("Oeste");
        jButtonOeste.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonOesteActionPerformed(evt);
            }
        });

        jButtonAtacar.setText("Atacar");
        jButtonAtacar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAtacarActionPerformed(evt);
            }
        });

        jButtonCurar.setText("Curar");
        jButtonCurar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCurarActionPerformed(evt);
            }
        });

        jButtonReiniciar.setText("Reiniciar");
        jButtonReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonReiniciarActionPerformed(evt);
            }
        });

        jButtonRancar.setText("Rancar");
        jButtonRancar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRancarActionPerformed(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Estado del juego"));

        jLabelVidaJugador.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelVidaJugador.setText("Vida jugador:");

        jLabelArmaJugador.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelArmaJugador.setText("Arma:");

        jLabelEnemigoInfo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelEnemigoInfo.setText("Enemigo actual:");

        jLabelVidaEnemigoInfo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelVidaEnemigoInfo.setText("Vida enemigo:");

        jLabelEscenaInfo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelEscenaInfo.setText("Escena:");

        jLabelVida.setText("vida");

        jLabelArma.setText("arma");

        jLabelEnemigo.setText("enemigo");

        jLabelNombre.setText("nombre");

        jLabelEscena.setText("escena");

        jLabelVidaEnemigo.setText("vida enemigo");

        jLabelJugadorNombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelJugadorNombre.setText("Jugador:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabelIconVidaEnemigo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelIconEscena, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabelIconArma, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelIconEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabelIconVidaJugador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelIconJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabelJugadorNombre)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jLabelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabelVidaJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabelVida, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabelVidaEnemigoInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelVidaEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabelEscenaInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelEscena, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabelEnemigoInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabelArmaJugador)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelArma, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(40, 40, 40)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelJugadorNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelNombre))
                        .addGap(15, 15, 15))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelIconJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIconVidaJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelVidaJugador)
                    .addComponent(jLabelVida, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIconArma, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelArmaJugador)
                    .addComponent(jLabelArma, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelIconEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelEnemigoInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabelEnemigo)))
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelVidaEnemigoInfo)
                        .addComponent(jLabelVidaEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabelIconVidaEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelEscenaInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelIconEscena, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelEscena, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 6, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Historia y mensajes"));

        jTextAreaHistoria.setColumns(20);
        jTextAreaHistoria.setRows(5);
        jScrollPane1.setViewportView(jTextAreaHistoria);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jScrollPane1.getAccessibleContext().setAccessibleParent(jTextAreaHistoria);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonNorte)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonSur)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonEste)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonOeste)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonAtacar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonCurar)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRancar)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonReiniciar)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 689, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(617, 617, 617))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabelImagen, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonNorte, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonSur, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonEste, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonOeste, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonAtacar, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonCurar, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonReiniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonRancar, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonNorteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNorteActionPerformed
        // TODO add your handling code here:
        escenaNorte();
    }//GEN-LAST:event_jButtonNorteActionPerformed

    private void jButtonAtacarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAtacarActionPerformed
        // TODO add your handling code here:
        atacar();
    }//GEN-LAST:event_jButtonAtacarActionPerformed

    private void jButtonEsteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEsteActionPerformed
        // TODO add your handling code here:
        escenaEste();
    }//GEN-LAST:event_jButtonEsteActionPerformed

    private void jButtonCurarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCurarActionPerformed
        // TODO add your handling code here:
        curar();
    }//GEN-LAST:event_jButtonCurarActionPerformed

    private void jButtonSurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSurActionPerformed
        // TODO add your handling code here:
        escenaSur();
    }//GEN-LAST:event_jButtonSurActionPerformed

    private void jButtonOesteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonOesteActionPerformed
        // TODO add your handling code here:
        escenaOeste();
    }//GEN-LAST:event_jButtonOesteActionPerformed

    private void jButtonReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonReiniciarActionPerformed
        // TODO add your handling code here:
        reiniciar();
    }//GEN-LAST:event_jButtonReiniciarActionPerformed

    private void jButtonRancarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRancarActionPerformed
        // TODO add your handling code here:
        rancarEnFichero();
    }//GEN-LAST:event_jButtonRancarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VentanaAventura.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaAventura.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaAventura.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaAventura.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaAventura().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAtacar;
    private javax.swing.JButton jButtonCurar;
    private javax.swing.JButton jButtonEste;
    private javax.swing.JButton jButtonNorte;
    private javax.swing.JButton jButtonOeste;
    private javax.swing.JButton jButtonRancar;
    private javax.swing.JButton jButtonReiniciar;
    private javax.swing.JButton jButtonSur;
    private javax.swing.JLabel jLabelArma;
    private javax.swing.JLabel jLabelArmaJugador;
    private javax.swing.JLabel jLabelEnemigo;
    private javax.swing.JLabel jLabelEnemigoInfo;
    private javax.swing.JLabel jLabelEscena;
    private javax.swing.JLabel jLabelEscenaInfo;
    private javax.swing.JLabel jLabelIconArma;
    private javax.swing.JLabel jLabelIconEnemigo;
    private javax.swing.JLabel jLabelIconEscena;
    private javax.swing.JLabel jLabelIconJugador;
    private javax.swing.JLabel jLabelIconVidaEnemigo;
    private javax.swing.JLabel jLabelIconVidaJugador;
    private javax.swing.JLabel jLabelImagen;
    private javax.swing.JLabel jLabelJugadorNombre;
    private javax.swing.JLabel jLabelNombre;
    private javax.swing.JLabel jLabelVida;
    private javax.swing.JLabel jLabelVidaEnemigo;
    private javax.swing.JLabel jLabelVidaEnemigoInfo;
    private javax.swing.JLabel jLabelVidaJugador;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextAreaHistoria;
    // End of variables declaration//GEN-END:variables
}
