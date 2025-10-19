(ns game.items
  (:require [game.core :as core]
            [game.entities :as entities]))

;;эффекты предметов
(def health-potion-effect
  #(core/update-character % :health + 30))

(def mana-potion-effect
  #(core/update-character % :mana + 25))

(def strength-potion-effect
  #(core/update-character % :strength + 5))

(def super-potion-effect
  #(-> %
       (core/update-character :health + 40)
       (core/update-character :mana + 20)))

;; Предметы с эффектами
(defrecord Item [name effect description])

(def items
  {:health-potion (->Item "Зелье здоровья" health-potion-effect "Восстанавливает 30 HP")
   :mana-potion (->Item "Зелье маны" mana-potion-effect "Восстанавливает 25 MP")
   :strength-potion (->Item "Зелье силы" strength-potion-effect "Увеличивает силу на 5")
   :super-potion (->Item "Супер зелье" super-potion-effect "Восстанавливает 40 HP и 20 MP")})

(defn use-item
  "Использование предмета на персонаже"
  [character item-key]
  (if (contains? (:inventory character) item-key)
    (let [item (get items item-key)
          new-character ((:effect item) character)]
      (entities/remove-from-inventory new-character item-key))
    character))

(defn apply-effects
  "Применяет последовательность эффектов к персонажу"
  [character effects]
  (reduce (fn [char effect] (effect char)) character effects))

(defn apply-to-party
  "Применяет эффект ко всему отряду персонажей"
  [party effect-fn]
  (map effect-fn party))