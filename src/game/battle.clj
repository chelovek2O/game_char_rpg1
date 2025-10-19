(ns game.battle
  (:require [game.core :as core]
            [game.entities :as entities]
            [game.items :as items]))

(defn create-battle-state
  "Создает начальное состояние битвы"
  [party enemies]
  {:party party
   :enemies enemies
   :turn 0})

(defn next-turn
  "Генерирует следующий ход в битве"
  [battle-state]
  (let [current-turn (:turn battle-state)
        party (:party battle-state)
        enemies (:enemies battle-state)]
    
    
    (lazy-seq
      (cons
        {:turn current-turn
         :party party
         :enemies enemies
         :actions (for [char party] 
                   {:character char
                    :action (rand-nth [:attack :heal :use-item])})}
        (next-turn (assoc battle-state 
                         :turn (inc current-turn)
                         :party (if (even? current-turn)
                                 (items/apply-to-party party #(core/update-character % :mana + 2))
                                 party)))))))

(defn execute-action
  "Выполняет действие в битве"
  [battle-state character action-type target & args]
  (case action-type
    :attack (update battle-state :enemies 
                   (fn [enemies]
                     (map #(if (= % target)
                            (entities/attack character %)
                            %)
                          enemies)))
    
    :heal (update battle-state :party
                 (fn [party]
                   (map #(if (= % character)
                          (entities/heal % (first args) (second args))
                          %)
                        party)))
    
    :use-item (update battle-state :party
                     (fn [party]
                       (map #(if (= % character)
                              (items/use-item % (first args))
                              %)
                            party)))
    battle-state))

(defn filter-alive
  "Фильтрует живых персонажей"
  [characters]
  (filter entities/is-alive? characters))

(defn battle-summary
  "Возвращает сводку по битве"
  [battle-state]
  (let [alive-party (filter-alive (:party battle-state))
        alive-enemies (filter-alive (:enemies battle-state))]
    {:turn (:turn battle-state)
     :party-count (count alive-party)
     :enemies-count (count alive-enemies)
     :party-health (map :health alive-party)
     :enemies-health (map :health alive-enemies)}))