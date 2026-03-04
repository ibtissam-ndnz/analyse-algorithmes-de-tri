import csv
import os
import matplotlib.pyplot as plt


CSV_PATH = "../output/results.csv"
GRAPH_DIR = "../output/graphs"

os.makedirs(GRAPH_DIR, exist_ok=True)

algos = []
sizes = []
times = []
comparisons = []
accesses = []
assignments = []

with open(CSV_PATH, newline="") as f:
    reader = csv.reader(f)
    for row in reader:
        algo, size, time, comp, acc, assign = row
        algos.append(algo)
        sizes.append(int(size))
        times.append(int(time))
        comparisons.append(int(comp))
        accesses.append(int(acc))
        assignments.append(int(assign))


# Fonction générique pour tracer

def plot_metric(values, title, ylabel, filename):
    plt.figure()
    plt.bar(algos, values)
    plt.title(title)
    plt.ylabel(ylabel)
    plt.xticks(rotation=45)
    plt.tight_layout()
    plt.savefig(os.path.join(GRAPH_DIR, filename))
    plt.close()


# Création de tous les graphes


plot_metric(times,
            "Temps d'exécution (ns)",
            "Nanosecondes",
            "time.png")

plot_metric(comparisons,
            "Nombre de comparaisons",
            "Comparaisons",
            "comparisons.png")

plot_metric(accesses,
            "Nombre d'accès",
            "Accès",
            "accesses.png")

plot_metric(assignments,
            "Nombre d'assignations",
            "Assignations",
            "assignments.png")

print("Graphiques générés dans output/graphs/")
